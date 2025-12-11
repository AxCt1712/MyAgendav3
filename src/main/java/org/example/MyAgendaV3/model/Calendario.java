package org.example.MyAgendaV3.model;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import java.time.LocalDate;

@Entity
@Getter @Setter
public class Calendario extends BaseEntity {
    private LocalDate fecha;

    //hoola
}
