package edu.dev.accessControl.core.ports;

import edu.dev.accessControl.adapter.entities.VisitorEntity;
import edu.dev.accessControl.core.domain.Visitor;

import java.util.List;
import java.util.Optional;

public interface VisitorRepositoryPort {

    public Visitor create(Visitor visitor);

    public Optional<Visitor> getByRg(String rg);

    List<Visitor> listAll();
}
