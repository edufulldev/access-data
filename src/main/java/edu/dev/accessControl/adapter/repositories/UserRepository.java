package edu.dev.accessControl.adapter.repositories;

import edu.dev.accessControl.adapter.entities.UserEntity;
import edu.dev.accessControl.core.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByEmail(String email);
}
