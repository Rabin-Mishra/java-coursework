import jakarta.mail.*;
import java.util.Properties;

public class ReadMail {
    public static void main(String[] args) throws Exception {
        String user = "yourname@gmail.com";
        String pass = System.getenv("MAIL_APP_PASSWORD");

        Session session = Session.getInstance(new Properties());
        Store store = session.getStore("imaps");  // IMAP + SSL
        store.connect("imap.gmail.com", user, pass);

        Folder inbox = store.getFolder("INBOX");
        inbox.open(Folder.READ_ONLY);
        int total = inbox.getMessageCount();
        System.out.println("Messages in inbox: " + total);

        if (total > 0) {  // last 5 mails
            int from = Math.max(1, total - 4);
            for (Message m : inbox.getMessages(from, total))
                System.out.println(m.getFrom()[0] + " | "
                                   + m.getSubject());
        }

        inbox.close(false);
        store.close();
    }
}
