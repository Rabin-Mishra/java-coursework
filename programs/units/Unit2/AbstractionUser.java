import java.util.Scanner;

// Abstraction: the abstract class says WHAT must be done
abstract class User {
    protected String name, address;
    protected int age;

    abstract void getUserValue();          // HOW is left to the subclass
    abstract void displayUserDetail();

    final void process() {                 // template: fixed order of steps
        getUserValue();
        displayUserDetail();
    }
}

// The subclass OVERRIDES the abstract methods
class UserDetail extends User {
    @Override
    void getUserValue() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name    : ");  name = sc.nextLine();
        System.out.print("Enter address : ");  address = sc.nextLine();
        System.out.print("Enter age     : ");  age = sc.nextInt();
    }
    @Override
    void displayUserDetail() {
        System.out.println("---- User Detail ----");
        System.out.println("Name    : " + name);
        System.out.println("Address : " + address);
        System.out.println("Age     : " + age);
    }
}

public class AbstractionUser {
    public static void main(String[] args) {
        User u = new UserDetail();         // abstract reference, concrete object
        u.process();
    }
}
