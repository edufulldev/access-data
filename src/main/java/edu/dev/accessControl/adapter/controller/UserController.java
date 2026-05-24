package edu.dev.accessControl.adapter.controller;

import edu.dev.accessControl.adapter.converts.UserConvert;
import edu.dev.accessControl.adapter.dto.UserDto;
import edu.dev.accessControl.core.ports.UserServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserServicePort userServicePort;
    private final UserConvert userConvert;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto create(@RequestBody UserDto userDto) {
       return   userConvert.toDto(userServicePort.createUser(userConvert.toDomain(userDto)));
    }
}
