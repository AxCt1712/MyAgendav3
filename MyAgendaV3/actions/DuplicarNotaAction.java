package org.example.MyAgendaV3.actions;

import org.openxava.actions.*;
import org.openxava.jpa.XPersistence;
import org.example.MyAgendaV3.model.Nota;

public class DuplicarNotaAction extends ViewBaseAction {

    @Override
    public void execute() throws Exception {

        String notaId = getView().getValueString("id");

        if (notaId == null) {
            addError("Debes seleccionar una nota para duplicarla");
            return;
        }

        Nota original = XPersistence.getManager()
                .find(Nota.class, notaId);

        if (original == null) {
            addError("La nota no existe");
            return;
        }

        // Crear nueva copia
        Nota copia = new Nota();
        copia.setContenido(original.getContenido());
        copia.setFechaCreacion(original.getFechaCreacion());
        copia.setUsuario(original.getUsuario());
        copia.setTarea(original.getTarea());

        XPersistence.getManager().persist(copia);

        addMessage("Nota duplicada correctamente");
    }
}
