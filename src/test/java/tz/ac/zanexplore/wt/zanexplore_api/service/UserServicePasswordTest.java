package tz.ac.zanexplore.wt.zanexplore_api.service;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import tz.ac.zanexplore.wt.zanexplore_api.dto.LoginDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.UserCreateDto;
import tz.ac.zanexplore.wt.zanexplore_api.entity.User;
import tz.ac.zanexplore.wt.zanexplore_api.exception.InvalidCredentialsException;
import tz.ac.zanexplore.wt.zanexplore_api.repository.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserServicePasswordTest {

    private final UserRepository repository = mock(UserRepository.class);
    private final UserService service = new UserService(repository);

    private User user(String password) {
        User u = new User();
        u.setUserId(1);
        u.setFullName("Test User");
        u.setEmail("test@example.com");
        u.setPassword(password);
        u.setRole("TOURIST");
        return u;
    }

    @Test
    void createStoresBcryptHashNotPlainText() {
        when(repository.existsByEmail("test@example.com")).thenReturn(false);
        when(repository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));

        service.create(new UserCreateDto("Test User", "test@example.com", "secret123", "TOURIST"));

        verify(repository).save(argThat(u -> !u.getPassword().equals("secret123")
                && u.getPassword().startsWith("$2")
                && new BCryptPasswordEncoder().matches("secret123", u.getPassword())));
    }

    @Test
    void loginAcceptsCorrectPasswordForHashedAccount() {
        User u = user(new BCryptPasswordEncoder().encode("secret123"));
        when(repository.findByEmail("test@example.com")).thenReturn(Optional.of(u));

        assertEquals("test@example.com", service.login(new LoginDto("test@example.com", "secret123")).email());
    }

    @Test
    void loginRejectsWrongPasswordForHashedAccount() {
        User u = user(new BCryptPasswordEncoder().encode("secret123"));
        when(repository.findByEmail("test@example.com")).thenReturn(Optional.of(u));

        assertThrows(InvalidCredentialsException.class,
                () -> service.login(new LoginDto("test@example.com", "wrong")));
    }

    @Test
    void loginUpgradesLegacyPlainTextPassword() {
        User u = user("secret123");
        when(repository.findByEmail("test@example.com")).thenReturn(Optional.of(u));

        service.login(new LoginDto("test@example.com", "secret123"));

        assertNotEquals("secret123", u.getPassword());
        assertTrue(new BCryptPasswordEncoder().matches("secret123", u.getPassword()));
    }

    @Test
    void loginRejectsWrongPasswordForLegacyAccountWithoutUpgrading() {
        User u = user("secret123");
        when(repository.findByEmail("test@example.com")).thenReturn(Optional.of(u));

        assertThrows(InvalidCredentialsException.class,
                () -> service.login(new LoginDto("test@example.com", "wrong")));
        assertEquals("secret123", u.getPassword());
    }

    @Test
    void loginRejectsUnknownEmail() {
        when(repository.findByEmail("nobody@example.com")).thenReturn(Optional.empty());

        assertThrows(InvalidCredentialsException.class,
                () -> service.login(new LoginDto("nobody@example.com", "x")));
    }
}
