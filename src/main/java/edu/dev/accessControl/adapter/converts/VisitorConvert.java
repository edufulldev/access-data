package edu.dev.accessControl.adapter.converts;

import edu.dev.accessControl.adapter.dto.ResidentDto;
import edu.dev.accessControl.adapter.dto.VisitorDto;
import edu.dev.accessControl.core.domain.Person;
import edu.dev.accessControl.core.domain.Resident;
import edu.dev.accessControl.core.domain.Visitor;
import org.springframework.stereotype.Component;

@Component
public class VisitorConvert {

    public Visitor toDomain(VisitorDto visitorDto) {
        return new Visitor(visitorDto.getId(), visitorDto.getRg(),
        new Person(null, visitorDto.getName()));
    }
    public VisitorDto toDto(Visitor visitor) {
        return new VisitorDto(
                visitor.getId(),
                visitor.getRg(),
                visitor.getPerson().getName()
        );
    }

}
