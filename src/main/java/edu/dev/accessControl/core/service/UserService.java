package edu.dev.accessControl.core.service;

import edu.dev.accessControl.core.domain.User;
import edu.dev.accessControl.core.ports.UserRepositoryPort;
import edu.dev.accessControl.core.ports.UserServicePort;

public class UserService implements UserServicePort {

    private final UserRepositoryPort userRepositoryPort;

    public UserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public User createUser(User user) {
        User userExists =  userRepositoryPort.getByEmail(user.getEmail());

        if(userExists != null) {
            throw new IllegalArgumentException("user already exists");
        }

        return userRepositoryPort.create(user);
    }
}
