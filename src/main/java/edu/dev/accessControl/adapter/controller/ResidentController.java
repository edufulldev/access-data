package edu.dev.accessControl.adapter.controller;

import edu.dev.accessControl.adapter.converts.ResidentConvert;
import edu.dev.accessControl.adapter.dto.ResidentDto;
import edu.dev.accessControl.core.domain.Resident;
import edu.dev.accessControl.core.ports.ResidentServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/residents")
@RequiredArgsConstructor
public class ResidentController {

    private final ResidentServicePort residentServicePort;
    private final ResidentConvert residentConvert;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResidentDto create(@RequestBody ResidentDto residentDto) {

        Resident newResident = residentServicePort.createResident(residentConvert.toDomain(residentDto));
        return residentConvert.toDto(newResident);
    }

    @GetMapping
    public Collection<ResidentDto> findAll() {
        return residentServicePort.findAll()
                .stream()
                .map(residentConvert::toDto)
                .toList();
    }

}
