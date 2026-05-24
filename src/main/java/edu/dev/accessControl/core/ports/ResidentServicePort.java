package edu.dev.accessControl.core.ports;

import edu.dev.accessControl.core.domain.Resident;
import java.util.Collection;

public interface ResidentServicePort {

    Resident createResident(Resident resident);

    Collection<Resident> findAll();
}
