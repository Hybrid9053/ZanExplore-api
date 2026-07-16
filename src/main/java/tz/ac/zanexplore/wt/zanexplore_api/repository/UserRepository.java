package tz.ac.zanexplore.wt.zanexplore_api.repository;

import tz.ac.zanexplore.wt.zanexplore_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
}
