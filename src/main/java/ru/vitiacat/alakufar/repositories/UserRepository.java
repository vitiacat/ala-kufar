package ru.vitiacat.alakufar.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vitiacat.alakufar.entities.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
}
