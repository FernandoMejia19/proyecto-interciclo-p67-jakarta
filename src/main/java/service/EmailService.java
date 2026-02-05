package service;

import jakarta.ejb.Stateless;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

@Stateless
public class EmailService {

    public void enviar(String destino, String mensaje) {
        // 1. Configuración del Servidor SMTP (Ejemplo con Gmail)
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");

        // 2. Credenciales del Remitente
        final String usuario = "tu_correo@gmail.com"; 
        final String password = "tu_password_de_aplicacion"; // No es tu clave normal

        // 3. Crear la Sesión
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(usuario, password);
            }
        });

        try {
            // 4. Crear el mensaje
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(usuario));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destino));
            message.setSubject("Notificación de Asesoría - Sistema de Portafolios");
            message.setText(mensaje);

            // 5. Enviar
            Transport.send(message);
            
            System.out.println(" Correo enviado exitosamente a: " + destino);

        } catch (MessagingException e) {
            System.err.println(" Error al enviar correo: " + e.getMessage());
            throw new RuntimeException("No se pudo enviar el email: " + e.getMessage());
        }
    }
}