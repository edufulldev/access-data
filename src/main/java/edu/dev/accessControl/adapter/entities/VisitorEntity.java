package edu.dev.accessControl.adapter.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "tb_visitor")
public class VisitorEntity {

    @Id
    @GeneratedValue
    private Long id;
    private String rg;

    @OneToOne
    @JoinColumn(name = "person_id")
    private PersonEntity person;
}
