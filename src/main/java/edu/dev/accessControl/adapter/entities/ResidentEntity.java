package edu.dev.accessControl.adapter.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_resident")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ResidentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String cpf;
    private String adress;
    private String cellPhone;

    @OneToOne
    @JoinColumn(name = "person_id")
    private PersonEntity personEntity;
}
