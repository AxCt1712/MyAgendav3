package org.example.MyAgendaV3.util;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class EmailSender {

    public static void sendEmail(String to, String subject, String messageText) {
        try {
            Properties props = new Properties();

            // Config Gmail SMTP
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");

            // Tu correo y contraseña de APLICACIÓN
            String user = "axell.tapiacastillo@gmail.com";
            String pass = "enzk ndze rstx gtml"; // tu contraseña de aplicación

            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(user, pass);
                }
            });

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(user));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);
            message.setText(messageText);

            // Enviar en un hilo aparte
            new Thread(() -> {
                try {
                    Transport.send(message);
                    System.out.println("Correo enviado correctamente.");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
