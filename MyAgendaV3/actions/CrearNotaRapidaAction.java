package org.example.MyAgendaV3.actions;

import org.openxava.actions.ViewBaseAction;
import org.openxava.model.MapFacade;

import java.util.*;

public class CrearNotaRapidaAction extends ViewBaseAction {

    @Override
    public void execute() throws Exception {


        Object eventoId = getView().getValue("id");

        if (eventoId == null) {
            addError("Primero selecciona un evento");
            return;
        }

        Map<String, Object> valores = new HashMap<>();

        valores.put("contenido", "Nota rápida generada automáticamente ");
        valores.put("evento.id", eventoId);   // Solo enviar lo necesario

        // NO MANDAR estos porque causan errores:
        // valores.put("tarea.id", null);
        // valores.put("usuario.id", null);
        // valores.put("fechaCreacion", ... )  → ya se calcula solo

        MapFacade.create("Nota", valores);

        addMessage("Nota rápida creada con éxito");
    }
}