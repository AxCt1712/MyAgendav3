package org.example.MyAgendaV3.model;

import lombok.Getter;
import lombok.Setter;
import org.example.MyAgendaV3.calculators.EstadoTareaDefaultCalculator;
import org.openxava.annotations.*;
import org.openxava.calculators.CurrentLocalDateCalculator;

import javax.persistence.*;
import javax.validation.constraints.FutureOrPresent;
import java.time.LocalDate;

@View(members =
        "titulo, descripcion;" +
                "prioridad;" +
                "fechaLimite, fechaCreacion;" +
                "usuario, categoria;" +
                "acciones { marcarPendiente, marcarEnProceso, marcarRealizada }"
)
@Entity
@Getter @Setter
public class Tarea extends BaseEntity {

    @Required
    @Column(length = 250)
    private String titulo;

    @Column(length = 250)
    private String descripcion;

    @DefaultValueCalculator(CurrentLocalDateCalculator.class)
    @ReadOnly
    private LocalDate fechaCreacion;

    @FutureOrPresent(message = "No debe ser una fecha anterior")
    private LocalDate fechaLimite;

    @ManyToOne(optional = false)
    private Usuario usuario;

    @ManyToOne(optional = false)
    private Categoria categoria;

    @Enumerated(EnumType.STRING)
    @DefaultValueCalculator(EstadoTareaDefaultCalculator.class)
    private EstadoTarea estado;

    @PrePersist
    public void prePersist() {
        // Si por alguna razón viene null, lo dejamos siempre en PENDIENTE
        if (estado == null) {
            estado = EstadoTarea.PENDIENTE;
        }
    }

    @Enumerated(EnumType.STRING)
    private PrioridadTarea prioridad;

    // ======= ENVÍO DE EMAIL AUTOMÁTICO =======
    @PreUpdate
    public void checkHighPriority() {

        if (PrioridadTarea.ALTA.equals(prioridad)) {

            String destinatario = "axell.tapiacastillo@gmail.com";  // CORREGIDO
            String asunto = "Recordatorio: Tarea Prioridad ALTA";

            String mensaje =
                    "La tarea '" + titulo +
                            "' tiene prioridad ALTA.\n" +
                            "Fecha límite: " + fechaLimite;

            org.example.MyAgendaV3.util.EmailSender.sendEmail(destinatario, asunto, mensaje);
        }
    }
    @Column(nullable = false)
    private boolean recordatorioEnviado = false;
}
