package edu.dev.accessControl.core.service;

import edu.dev.accessControl.adapter.entities.VisitorEntity;
import edu.dev.accessControl.core.domain.Visitor;
import edu.dev.accessControl.core.exceptions.BusinessException;
import edu.dev.accessControl.core.ports.VisitorRepositoryPort;
import edu.dev.accessControl.core.ports.VisitorServicePort;

import java.util.List;

public class VisitorService implements VisitorServicePort {

    private final VisitorRepositoryPort visitorRepositoryPort;

    public VisitorService(VisitorRepositoryPort visitorRepositoryPort) {
        this.visitorRepositoryPort = visitorRepositoryPort;
    }


    @Override
    public Visitor createVisitor(Visitor visitor) {
       visitorRepositoryPort.getByRg(visitor.getRg())
               .ifPresent(V -> {
                   throw new BusinessException("The visitor already exists.");
               });

        return visitorRepositoryPort.create(visitor);
    }

    @Override
    public Visitor getByRg(String rg) {
        return visitorRepositoryPort.getByRg(rg)
                .orElseThrow(() -> new IllegalArgumentException("Visitor not found"));
    }

    @Override
    public List<Visitor> listAll() {
        return visitorRepositoryPort.listAll();
    }
}
