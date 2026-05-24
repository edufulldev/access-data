package edu.dev.accessControl.adapter.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "tb_user")
public class UserEntity {

    @Id
    @GeneratedValue
    private Long id;
    private String email;
    private String password;
    private Boolean adm;
    @OneToOne
    @JoinColumn(name = "person_id")
    private PersonEntity person;
}
