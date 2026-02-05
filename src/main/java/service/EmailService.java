package service;

import jakarta.ejb.Stateless;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

@Stateless
public class EmailService {

    public void enviar(String destino, String mensaje) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");

        // COLOCA TUS DATOS AQUÍ
        final String usuario = "fercholkm19@gmail.com"; 
        final String password = "lctrvdgskbpkmcbt"; // El que generaste en Google

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(usuario, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(usuario));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destino));
            message.setSubject("Prueba de Notificación");
            message.setText(mensaje);

            Transport.send(message);
            System.out.println("Correo enviado con éxito a: " + destino);
        } catch (MessagingException e) {
            throw new RuntimeException("Error SMTP: " + e.getMessage());
        }
    }

}