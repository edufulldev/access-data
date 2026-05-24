package edu.dev.accessControl.adapter.repositories;

import edu.dev.accessControl.adapter.entities.ResidentEntity;
import edu.dev.accessControl.core.domain.Resident;
import edu.dev.accessControl.core.ports.ResidentRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ResidentRepositoryAdapter implements ResidentRepositoryPort {

    private final ResidentRepository residentRepository;
    private final PersonRespositoryAdapter personRespositoryAdapter;
    private final ModelMapper modelMapper;

    @Override
    public Resident create(Resident resident) {

        ResidentEntity entity = modelMapper.map(resident, ResidentEntity.class);
        entity.setPersonEntity(personRespositoryAdapter.createPerson(resident.getPerson()));
        ResidentEntity newResident = residentRepository.save(entity);
        return modelMapper.map(newResident, Resident.class);
    }

    @Override
    public Resident getByCpf(String cpf) {
        ResidentEntity residentByCpf = residentRepository.findByCpf(cpf);

        if(residentByCpf == null) {
            return null;
        }

        return modelMapper.map(residentByCpf, Resident.class);
    }

    @Override
    public Collection<Resident> findAll() {
        return residentRepository.findAll()
                .stream()
                .map(residentEntity -> modelMapper.map(residentEntity, Resident.class))
                .toList();
    }

}
