import java.util.Scanner;

interface User {
    void getUserValue();          // public abstract (implicitly)
    void displayUserDetail();
}

class UserDetail implements User {
    private String name, address;
    private int age;

    @Override
    public void getUserValue() {                 // must be public
        Scanner sc = new Scanner(System.in);
        System.out.print("Name    : ");  name = sc.nextLine();
        System.out.print("Address : ");  address = sc.nextLine();
        System.out.print("Age     : ");  age = sc.nextInt();
    }
    @Override
    public void displayUserDetail() {
        System.out.println(name + " | " + address + " | " + age);
    }
}

public class UserApp {
    public static void main(String[] args) {
        User u = new UserDetail();     // upcasting to the interface
        u.getUserValue();
        u.displayUserDetail();
    }
}
