package edu.dev.accessControl.adapter.repositories;

import edu.dev.accessControl.adapter.entities.PersonEntity;
import edu.dev.accessControl.core.domain.Person;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PersonRespositoryAdapter {

    private final PersonRepository personRepository;
    private final ModelMapper modelMapper;

    public PersonEntity createPerson(Person person) {
        PersonEntity personEntity = modelMapper.map(person, PersonEntity.class);

        return personRepository.save(personEntity);
    }
}
