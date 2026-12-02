import java.util.Scanner;
interface User {
    void getUserValue();
    void displayUserDetail();
}
class UserDetail implements User {
    private String name, address;
    private int age;
    public void getUserValue() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name: ");    name = sc.nextLine();
        System.out.print("Address: "); address = sc.nextLine();
        System.out.print("Age: ");     age = sc.nextInt();
    }
    public void displayUserDetail() {
        System.out.println(name + " | " + address + " | " + age);
    }
}
public class UserApp {
    public static void main(String[] args) {
        User u = new UserDetail();     // upcasting to interface
        u.getUserValue();
        u.displayUserDetail();
    }
}
