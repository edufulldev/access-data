package edu.dev.accessControl.adapter.repositories;

import edu.dev.accessControl.adapter.entities.PersonEntity;
import edu.dev.accessControl.adapter.entities.UserEntity;
import edu.dev.accessControl.core.domain.Person;
import edu.dev.accessControl.core.domain.User;
import edu.dev.accessControl.core.ports.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter  implements UserRepositoryPort {

    private final UserRepository userRepository;
    private final PersonRespositoryAdapter personRespositoryAdapter;
    private final ModelMapper modelMapper;

    @Override
    public User create(User user) {

        UserEntity userEntity = modelMapper.map(user, UserEntity.class);
        userEntity.setPerson(personRespositoryAdapter.createPerson(user.getPerson()));
        UserEntity newUser = userRepository.save(userEntity);

        return modelMapper.map(newUser, User.class);
    }

    @Override
    public User getByEmail(String email) {
       UserEntity userByEmail = userRepository.findByEmail(email);

       if(userByEmail == null) {
           return null;
       }

        return modelMapper.map(userByEmail, User.class);
    }


}
