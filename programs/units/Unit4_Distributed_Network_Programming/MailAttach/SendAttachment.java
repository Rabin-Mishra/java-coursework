import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.File;
import java.nio.file.*;
import java.util.Properties;

// MIME multipart: an HTML body + a file attachment
public class SendAttachment {
    public static void main(String[] args) throws Exception {
        Files.writeString(Path.of("marks.csv"), "roll,name,marks\n101,Aarav,85\n102,Sita,92\n");
        Properties p = new Properties();
        p.put("mail.smtp.host", "localhost");
        p.put("mail.smtp.port", "2525");
        Session session = Session.getInstance(p);

        MimeMessage msg = new MimeMessage(session);
        msg.setFrom(new InternetAddress("rabin@cosmos.edu.np"));
        msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse("hod@cosmos.edu.np"));
        msg.setSubject("Unit 4 marks");

        MimeBodyPart html = new MimeBodyPart();                    // part 1: HTML text
        html.setContent("<h3>Marks attached</h3><p>Please find the CSV.</p>", "text/html; charset=UTF-8");
        MimeBodyPart file = new MimeBodyPart();                    // part 2: attachment
        file.attachFile(new File("marks.csv"));

        Multipart mp = new MimeMultipart();
        mp.addBodyPart(html);
        mp.addBodyPart(file);
        msg.setContent(mp);
        Transport.send(msg);
        System.out.println("Sent with " + mp.getCount() + " MIME parts: " + html.getContentType().split(";")[0]
                           + " + " + file.getFileName());
    }
}
