package edu.dev.accessControl.core.ports;

import edu.dev.accessControl.adapter.entities.VisitorEntity;
import edu.dev.accessControl.core.domain.Visitor;

import java.util.List;

public interface VisitorServicePort {

    Visitor createVisitor(Visitor visitor);

    Visitor getByRg(String rg);

    List<Visitor> listAll();
}
