package edu.dev.accessControl.infra;

import edu.dev.accessControl.core.ports.*;
import edu.dev.accessControl.core.service.ResidentService;
import edu.dev.accessControl.core.service.UserService;
import edu.dev.accessControl.core.service.VisitorService;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Bean
    public UserServicePort userServiceImpl(UserRepositoryPort userRepositoryPort) {

        return new  UserService(userRepositoryPort);
    }

    @Bean
    public ResidentServicePort residentServicePort(ResidentRepositoryPort residentRepositoryPort) {
        return new ResidentService(residentRepositoryPort);
    }

    @Bean
    public VisitorServicePort visitorServicePort(VisitorRepositoryPort visitorRepositoryPort) {
        return new VisitorService(visitorRepositoryPort);
    }


}
