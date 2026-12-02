package cosmos.di;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

interface MessageService { String send(String to, String msg); }

@Component                                         // a bean: Spring creates it
class EmailService implements MessageService {
    public String send(String to, String msg) { return "Email to " + to + ": " + msg; }
}

@Component
class Notifier {
    private final MessageService service;
    Notifier(MessageService service) {             // constructor injection by Spring
        this.service = service;
        System.out.println("container created Notifier with "
                           + service.getClass().getSimpleName());
    }
    void notifyStudent(String who) { System.out.println(service.send(who, "Exam on Sunday")); }
}

@ComponentScan                                     // find @Component classes in this package
public class SpringDiDemo {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx =
                 new AnnotationConfigApplicationContext(SpringDiDemo.class)) {  // IoC container
            Notifier n = ctx.getBean(Notifier.class);                          // ask, don't new
            n.notifyStudent("sita@cosmos.edu.np");
            System.out.println("same bean again? " + (n == ctx.getBean(Notifier.class)));
        }
    }
}
