package edu.dev.accessControl.core.service;

import edu.dev.accessControl.core.domain.Resident;
import edu.dev.accessControl.core.ports.ResidentRepositoryPort;
import edu.dev.accessControl.core.ports.ResidentServicePort;

import java.util.Collection;

public class ResidentService implements ResidentServicePort {

    private final ResidentRepositoryPort residentRepositoryPort;

    public ResidentService(ResidentRepositoryPort residentRepositoryPort) {
        this.residentRepositoryPort = residentRepositoryPort;
    }

    @Override
    public Resident createResident(Resident resident) {
        Resident residentExist = residentRepositoryPort.getByCpf(resident.getCpf());

        if(residentExist != null) {
            throw new IllegalArgumentException("Resident already exist");
        }

        return residentRepositoryPort.create(resident);
    }

    @Override
    public Collection<Resident> findAll() {
        return residentRepositoryPort. findAll();
    }
}
