import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class SendMail {
    public static void main(String[] args) throws Exception {
        String from = "yourname@gmail.com";
        // app password comes from an environment variable
        String pass = System.getenv("MAIL_APP_PASSWORD");

        Properties p = new Properties();  // 1. settings
        p.put("mail.smtp.host", "smtp.gmail.com");
        p.put("mail.smtp.port", "587");
        p.put("mail.smtp.auth", "true");
        p.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(p,  // 2. session
            new Authenticator() {
                protected PasswordAuthentication
                        getPasswordAuthentication() {
                    return new PasswordAuthentication(from, pass);
                }
            });

        Message msg = new MimeMessage(session);  // 3. message
        msg.setFrom(new InternetAddress(from));
        msg.setRecipients(Message.RecipientType.TO,
                InternetAddress.parse("student@example.com"));
        msg.setSubject("Unit 4 - Java Mail test");
        msg.setText("Namaste! This email was sent from Java.");

        Transport.send(msg);  // 4. send
        System.out.println("Email sent successfully");
    }
}
