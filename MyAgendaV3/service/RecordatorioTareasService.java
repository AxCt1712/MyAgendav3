package org.example.MyAgendaV3.service;

import org.example.MyAgendaV3.model.EstadoTarea;
import org.example.MyAgendaV3.model.Tarea;
import org.openxava.jpa.XPersistence;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.persistence.Query;
import java.time.LocalDate;
import java.util.List;
import java.util.Properties;

public class RecordatorioTareasService {

    public static void enviarRecordatorios() {

        System.out.println(">>> Entré a enviarRecordatorios()");

        LocalDate manana = LocalDate.now().plusDays(1);
        System.out.println(">>> Buscando tareas que vencen en: " + manana);

        Query q = XPersistence.getManager().createQuery(
                "from Tarea t where t.fechaLimite = :manana and t.estado <> :realizada and t.recordatorioEnviado = false"
        );
        q.setParameter("manana", manana);
        q.setParameter("realizada", EstadoTarea.REALIZADA);

        List<Tarea> tareas = q.getResultList();

        System.out.println(">>> Tareas encontradas: " + tareas.size());

        for (Tarea t : tareas) {

            System.out.println(">>> Procesando tarea: " + t.getTitulo());

            if (t.getUsuario() == null || t.getUsuario().getEmail() == null) {
                System.out.println(">>> Sin usuario o sin email → se omite");
                continue;
            }

            System.out.println(">>> Enviando a: " + t.getUsuario().getEmail());

            enviarCorreo(
                    t.getUsuario().getEmail(),
                    t.getTitulo(),
                    t.getDescripcion()
            );

            t.setRecordatorioEnviado(true);
            XPersistence.getManager().merge(t);
        }
    }

    private static void enviarCorreo(String para, String titulo, String descripcion) {

        System.out.println(">>> Entrando a enviarCorreo() para: " + para);

        final String remitente = "TU_CORREO@gmail.com";      // ← CAMBIA ESTO
        final String password = "TU_APP_PASSWORD";           // ← CAMBIA ESTO

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(remitente, password);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(remitente));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(para));
            message.setSubject("Recordatorio: tarea vence mañana");
            message.setText("Tu tarea '" + titulo + "' vence mañana.\n\nDescripción:\n" + descripcion);

            Transport.send(message);

            System.out.println(">>> CORREO ENVIADO ");

        } catch (MessagingException e) {
            System.out.println(">>> ERROR AL ENVIAR CORREO ");
            e.printStackTrace();
        }
    }
}