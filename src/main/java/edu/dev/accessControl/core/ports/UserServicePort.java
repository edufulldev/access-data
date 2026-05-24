package edu.dev.accessControl.core.ports;

import edu.dev.accessControl.core.domain.User;

public interface UserServicePort {

    User createUser(User user);
}
