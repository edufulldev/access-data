package edu.dev.accessControl.adapter.converts;

import edu.dev.accessControl.adapter.dto.UserDto;
import edu.dev.accessControl.core.domain.Person;
import edu.dev.accessControl.core.domain.User;
import org.springframework.stereotype.Component;

@Component
public class UserConvert {

    public User toDomain(UserDto userDto) {
        return new User(
                userDto.getId(),
                userDto.getEmail(),
                userDto.getPassword(),
                userDto.getAdm(),
                new Person(null, userDto.getName() )
        );
    }

    public UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getPerson().getName(), user.getEmail(), user.getPassword(), user.getAdm());
    }
}
