package edu.dev.accessControl.adapter.controller;

import edu.dev.accessControl.adapter.converts.VisitorConvert;
import edu.dev.accessControl.adapter.dto.VisitorDto;
import edu.dev.accessControl.core.domain.Visitor;
import edu.dev.accessControl.core.ports.VisitorServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/visitors")
@RequiredArgsConstructor
public class VisitorController {

    private final VisitorConvert visitorConvert;
    private final VisitorServicePort visitorServicePort;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VisitorDto create(@RequestBody VisitorDto visitorDto) {
        Visitor visitor =  visitorServicePort.createVisitor(visitorConvert.toDomain(visitorDto));
        return visitorConvert.toDto(visitor);
    }
    @GetMapping
    public List<VisitorDto> listAll() {
        return visitorServicePort.listAll().stream()
                .map(visitorConvert::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{rg}")
    public VisitorDto getByRg(@PathVariable String rg) {
        return visitorConvert.toDto(visitorServicePort.getByRg(rg));
    }
}
