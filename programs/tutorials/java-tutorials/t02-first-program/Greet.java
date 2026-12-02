// Reads command-line arguments: java Greet Sita Ram
public class Greet {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java Greet <name> [<name> ...]");
            return;
        }
        for (String name : args) {
            System.out.println("Namaste, " + name + "!");
        }
        System.out.println("Greeted " + args.length + " people.");
    }
}
