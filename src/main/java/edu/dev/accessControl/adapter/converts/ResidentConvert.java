package edu.dev.accessControl.adapter.converts;

import edu.dev.accessControl.adapter.dto.ResidentDto;
import edu.dev.accessControl.core.domain.Person;
import edu.dev.accessControl.core.domain.Resident;
import org.springframework.stereotype.Component;

@Component
public class ResidentConvert {

    public Resident toDomain(ResidentDto residentDto) {
        return new Resident(
                residentDto.getId(),
                residentDto.getCpf(),
                residentDto.getAdress(),
                residentDto.getCellPhone(),
                new Person(null, residentDto.getName())
        );
    }
    public ResidentDto toDto(Resident resident) {
        return new ResidentDto(
                resident.getId(),
                resident.getPerson().getName(),
                resident.getCpf(),
                resident.getAdress(),
                resident.getCellPhone()
        );
    }

}
