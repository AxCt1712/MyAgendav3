package org.example.MyAgendaV3.model;

import org.example.MyAgendaV3.util.EmailSender;

public class TestEmail {
    public static void main(String[] args) {
        System.out.println("Enviando correo...");

        EmailSender.sendEmail(
                "axell.tapiacastillo@gmail.com",
                "PRUEBA DE ENVÍO",
                "Si lees esto, tu envío SMTP está funcionando."
        );

        System.out.println("Correo enviado (si no hay error en consola).");
    }
}
