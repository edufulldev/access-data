package edu.dev.accessControl.core.ports;

import edu.dev.accessControl.core.domain.Resident;
import edu.dev.accessControl.core.domain.User;

import java.util.Collection;

public interface ResidentRepositoryPort {

    public Resident create(Resident resident);

    public Resident getByCpf(String cpf);

    public Collection<Resident> findAll();
}
