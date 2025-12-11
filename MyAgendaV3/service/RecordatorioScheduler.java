package org.example.MyAgendaV3.service;

import java.util.Timer;
import java.util.TimerTask;

public class RecordatorioScheduler {

    public static void iniciar() {
        Timer timer = new Timer(true);

        // Ejecutar cada 24 horas
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                System.out.println(">>> EJECUTANDO JOB AUTOMÁTICO DE RECORDATORIOS");
                RecordatorioTareasService.enviarRecordatorios();
            }
        }, 0, 24 * 60 * 60 * 1000);
    }

    public static void probarEnvioManual() {
        System.out.println(">>> Probando envío MANUAL de recordatorios...");
        RecordatorioTareasService.enviarRecordatorios();
        System.out.println(">>> Fin de la prueba manual de recordatorios.");
    }
}
