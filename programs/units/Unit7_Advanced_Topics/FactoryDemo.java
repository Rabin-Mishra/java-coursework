// ---- Product interface and concrete products ----
interface Notification { void send(String msg); }

class EmailNotification implements Notification {
    public void send(String msg) { System.out.println("Email: " + msg); }
}
class SmsNotification implements Notification {
    public void send(String msg) { System.out.println("SMS  : " + msg); }
}
class PushNotification implements Notification {
    public void send(String msg) { System.out.println("Push : " + msg); }
}

// ---- (a) Simple factory: one method decides the class ----
class NotificationFactory {
    static Notification create(String type) {
        return switch (type.toLowerCase()) {
            case "email" -> new EmailNotification();
            case "sms"   -> new SmsNotification();
            case "push"  -> new PushNotification();
            default -> throw new IllegalArgumentException("Unknown type: " + type);
        };
    }
}

// ---- (b) GoF Factory Method: subclasses decide the class ----
abstract class Notifier {
    abstract Notification createNotification();         // the factory method
    void notifyUser(String msg) {                       // uses the product
        Notification n = createNotification();
        n.send(msg);
    }
}
class EmailNotifier extends Notifier {
    Notification createNotification() { return new EmailNotification(); }
}
class SmsNotifier extends Notifier {
    Notification createNotification() { return new SmsNotification(); }
}

public class FactoryDemo {
    public static void main(String[] args) {
        System.out.println("-- simple factory --");
        for (String t : new String[]{"email", "sms", "push"})
            NotificationFactory.create(t).send("Result published");

        System.out.println("-- factory method --");
        Notifier[] notifiers = { new EmailNotifier(), new SmsNotifier() };
        for (Notifier nf : notifiers) nf.notifyUser("Fee due on Friday");

        try {
            NotificationFactory.create("fax");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
