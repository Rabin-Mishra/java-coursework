// Inversion of Control by hand - what Spring does for you
interface MessageService {
    String send(String to, String msg);
}

class EmailService implements MessageService {
    public String send(String to, String msg) {
        return "Email to " + to + ": " + msg;
    }
}

class SmsService implements MessageService {
    public String send(String to, String msg) {
        return "SMS to " + to + ": " + msg;
    }
}

class Notifier {                                   // depends on an INTERFACE
    private final MessageService service;

    Notifier(MessageService service) {             // dependency is INJECTED
        this.service = service;
    }

    void notifyStudent(String who) {
        System.out.println(service.send(who, "Exam on Sunday"));
    }
}

public class DiDemo {
    public static void main(String[] args) {
        // the "container" (here: main) creates and wires objects
        Notifier byEmail = new Notifier(new EmailService());
        Notifier bySms   = new Notifier(new SmsService());
        byEmail.notifyStudent("sita@cosmos.edu.np");
        bySms.notifyStudent("98XXXXXXXX");
    }
}
