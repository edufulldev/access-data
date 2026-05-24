package edu.dev.accessControl.adapter.repositories;


import edu.dev.accessControl.adapter.entities.VisitorEntity;
import edu.dev.accessControl.core.domain.Visitor;
import edu.dev.accessControl.core.ports.VisitorRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class VisitorRepositoryAdapter implements VisitorRepositoryPort {

    private final VisitorRepository visitorRepository;
    private final PersonRespositoryAdapter personRespositoryAdapter;
    private final ModelMapper modelMapper;

    @Override
    public Visitor create(Visitor visitor) {
        VisitorEntity entity = modelMapper.map(visitor, VisitorEntity.class);
        entity.setPerson(personRespositoryAdapter.createPerson(visitor.getPerson()));
        return modelMapper.map(visitorRepository.save(entity), Visitor.class);
    }

    @Override
    public Optional<Visitor> getByRg(String rg) {
        return visitorRepository.findByRg(rg).map(
                visitorEntity -> modelMapper.map(visitorEntity, Visitor.class));
    }

    @Override
    public List<Visitor> listAll() {
        return visitorRepository.findAll().stream()
                .map(visitorEntity -> modelMapper.map(visitorEntity, Visitor.class))
                .toList();
    }
}
