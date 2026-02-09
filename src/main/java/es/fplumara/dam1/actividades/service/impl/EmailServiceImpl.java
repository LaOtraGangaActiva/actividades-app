package es.fplumara.dam1.actividades.service.impl;

import es.fplumara.dam1.actividades.service.EmailService;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EmailServiceImpl implements EmailService {

    private static final String HOST = "smtp.gmail.com";
    private static final int PORT = 587;

    private final String emailAccount;
    private final String emailPassword;

    public EmailServiceImpl() {
        emailAccount = System.getenv("Email_Account");
        emailPassword = System.getenv("Email_Password");

        if (emailAccount == null || emailPassword == null) {
            throw new IllegalStateException(
                    "Environment variables Email_Account and Email_Password must be defined"
            );
        }
    }

    @Override
    public void sendEmail(String to, String subject, String body) {

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", HOST);
        props.put("mail.smtp.port", String.valueOf(PORT));

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(emailAccount, emailPassword);
            }
        });

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(emailAccount));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            msg.setSubject(subject);
            msg.setText(body);

            Transport.send(msg);
            System.out.println("Correo enviado OK");

        } catch (MessagingException e) {
            throw new RuntimeException("Error enviando correo", e);
        }
    }

    public static void main(String[] args) {
        EmailServiceImpl emailService = new EmailServiceImpl();
        emailService.sendEmail("jose.vargas21.sanchez@gmail.com", "Prueba EmailService", "Envio");
    }
}
