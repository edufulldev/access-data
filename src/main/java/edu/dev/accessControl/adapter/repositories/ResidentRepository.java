package edu.dev.accessControl.adapter.repositories;

import edu.dev.accessControl.adapter.entities.ResidentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResidentRepository extends JpaRepository<ResidentEntity, Long> {
    ResidentEntity findByCpf(String cpf);
}
