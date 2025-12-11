package org.example.MyAgendaV3.actions;

import org.openxava.actions.ViewBaseAction;
import org.example.MyAgendaV3.model.*;

public class MarcarPendienteAction extends ViewBaseAction {

    @Override
    public void execute() throws Exception {
        Tarea tarea = (Tarea) getView().getEntity();
        tarea.setEstado(EstadoTarea.PENDIENTE);
        getView().refresh();
        addMessage("Estado cambiado a PENDIENTE");
    }
}
