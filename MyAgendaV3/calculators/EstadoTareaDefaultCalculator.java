package org.example.MyAgendaV3.calculators;

import org.openxava.calculators.ICalculator;
import org.example.MyAgendaV3.model.EstadoTarea;

public class EstadoTareaDefaultCalculator implements ICalculator {

    @Override
    public Object calculate() throws Exception {
        return EstadoTarea.PENDIENTE;
    }
}
