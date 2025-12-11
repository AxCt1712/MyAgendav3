package org.example.MyAgendaV3.model;

import lombok.Getter;
import lombok.Setter;
import javax.persistence.Column;
import javax.persistence.Entity;


@Entity
@Getter
@Setter

public class Usuario extends BaseEntity {

    @Column(length = 50, unique = true)
    private String username;

    @Column(length = 250)
    private String password;

    @Column(length = 100)
    private String email;

}


