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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository repository;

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
        u.setPassword(dto.password());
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

    @Transactional(readOnly = true)
    public UserResponseDto login(LoginDto dto) {
        User u = repository.findByEmail(dto.email())
                .orElseThrow(InvalidCredentialsException::new);
        if (!u.getPassword().equals(dto.password())) {
            throw new InvalidCredentialsException();
        }
        return UserResponseDto.from(u);
    }
}
