package org.example.MyAgendaV3.model;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Required;
import org.openxava.annotations.TextArea;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
public class Evento extends BaseEntity {

    @Required
    @Column(length = 100)
    private String titulo;

    @TextArea
    @Column(length = 250)
    private String descripcion;

    @Required
    private LocalDate fecha;

    private LocalTime horaInicio;
    private LocalTime horaFin;

    // Prioridad del evento
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PrioridadTarea prioridad;

    @ManyToOne
    private Calendario calendario;

    // ==========================
    //  ENVÍO AUTOMÁTICO DE EMAIL
    // ==========================
    @PrePersist
    @PreUpdate
    public void checkHighPriorityEvento() {

        if (PrioridadTarea.ALTA.equals(prioridad)) {

            String destinatario = "axell.tapiacastillo@gmail.com";
            String asunto = "Recordatorio: Evento de Prioridad ALTA";
            String mensaje =
                    "El evento '" + titulo + "' tiene PRIORIDAD ALTA.\n" +
                            "Fecha: " + fecha + "\n" +
                            "Hora: " + (horaInicio != null ? horaInicio : "sin hora") +
                            " - " + (horaFin != null ? horaFin : "sin hora") + "\n\n" +
                            "Descripción:\n" + descripcion;

            org.example.MyAgendaV3.util.EmailSender.sendEmail(destinatario, asunto, mensaje);
        }
    }
}
