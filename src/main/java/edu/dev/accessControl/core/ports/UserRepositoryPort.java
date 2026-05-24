package edu.dev.accessControl.core.ports;

import edu.dev.accessControl.core.domain.User;

public interface UserRepositoryPort {

    public User create(User user);

    public User getByEmail(String email);
}
