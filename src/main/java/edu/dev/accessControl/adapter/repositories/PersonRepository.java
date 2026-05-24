package edu.dev.accessControl.adapter.repositories;

import edu.dev.accessControl.adapter.entities.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<PersonEntity, Long> {

}
