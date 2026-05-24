package edu.dev.accessControl.adapter.dto;

import edu.dev.accessControl.core.domain.Person;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ResidentDto {

    private Long id;
    private String name;
    private String cpf;
    private String adress;
    private String cellPhone;

}
