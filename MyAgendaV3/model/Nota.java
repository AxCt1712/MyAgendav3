package org.example.MyAgendaV3.model;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.*;
import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Nota extends BaseEntity {

    @Required
    @TextArea
    @Column(length = 300)
    private String contenido;

    @DefaultValueCalculator(org.openxava.calculators.CurrentLocalDateCalculator.class)
    @ReadOnly
    private LocalDate fechaCreacion;

    @ManyToOne(optional = true)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tarea_id")
    @DescriptionsList(descriptionProperties = "titulo")
    private Tarea tarea;

    // ======= ENVÍO DE CORREO SI LA TAREA ES PRIORIDAD ALTA =======
    @PrePersist
    public void checkHighPriorityNota() {

        try {
            if (tarea != null &&
                    tarea.getPrioridad() != null &&
                    PrioridadTarea.ALTA.equals(tarea.getPrioridad())) {

                String destinatario = "axell.tapiacastillo@gmail.com";
                String asunto = "Recordatorio: Nota asociada a Tarea Prioridad ALTA";
                String mensaje =
                        "La nota: " + contenido +
                                "\nEstá vinculada a la tarea: " + tarea.getTitulo() +
                                "\nPrioridad: ALTA";

                org.example.MyAgendaV3.util.EmailSender.sendEmail(destinatario, asunto, mensaje);
            }
        }
        catch (Exception ex) {
            ex.printStackTrace(); // Evita que explote OpenXava
        }
    }
}
