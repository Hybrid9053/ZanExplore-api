package tz.ac.zanexplore.wt.zanexplore_api.service;

import tz.ac.zanexplore.wt.zanexplore_api.dto.LoginDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.UserCreateDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.UserResponseDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.UserUpdateDto;
import tz.ac.zanexplore.wt.zanexplore_api.entity.User;
import tz.ac.zanexplore.wt.zanexplore_api.exception.EmailAlreadyUsedException;
import tz.ac.zanexplore.wt.zanexplore_api.exception.InvalidCredentialsException;
import tz.ac.zanexplore.wt.zanexplore_api.exception.UserNotFoundException;
import tz.ac.zanexplore.wt.zanexplore_api.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> findAll() {
        return repository.findAll().stream().map(UserResponseDto::from).toList();
    }

    @Transactional(readOnly = true)
    public UserResponseDto findById(Integer id) {
        User u = repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        return UserResponseDto.from(u);
    }

    public UserResponseDto create(UserCreateDto dto) {
        if (repository.existsByEmail(dto.email())) {
            throw new EmailAlreadyUsedException(dto.email());
        }
        User u = new User();
        u.setFullName(dto.fullName());
        u.setEmail(dto.email());
        u.setPassword(passwordEncoder.encode(dto.password()));
        u.setRole(dto.role());
        return UserResponseDto.from(repository.save(u));
    }

    public UserResponseDto update(Integer id, UserUpdateDto dto) {
        User u = repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        if (!u.getEmail().equals(dto.email()) && repository.existsByEmail(dto.email())) {
            throw new EmailAlreadyUsedException(dto.email());
        }
        u.setFullName(dto.fullName());
        u.setEmail(dto.email());
        u.setRole(dto.role());
        return UserResponseDto.from(u);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        repository.deleteById(id);
    }

    public UserResponseDto login(LoginDto dto) {
        User u = repository.findByEmail(dto.email())
                .orElseThrow(InvalidCredentialsException::new);
        String stored = u.getPassword();
        if (isBcryptHash(stored)) {
            if (!passwordEncoder.matches(dto.password(), stored)) {
                throw new InvalidCredentialsException();
            }
        } else {
            // Account created before passwords were hashed: check the old
            // plain-text value once, then replace it with a BCrypt hash.
            if (stored == null || !java.security.MessageDigest.isEqual(
                    stored.getBytes(java.nio.charset.StandardCharsets.UTF_8),
                    dto.password().getBytes(java.nio.charset.StandardCharsets.UTF_8))) {
                throw new InvalidCredentialsException();
            }
            u.setPassword(passwordEncoder.encode(dto.password()));
        }
        return UserResponseDto.from(u);
    }

    private static boolean isBcryptHash(String value) {
        return value != null && value.matches("^\\$2[aby]\\$\\d{2}\\$.{53}$");
    }
}
