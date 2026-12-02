public class IfElse {
    public static void main(String[] args) {
        int time = 20;
        // simple if
        if (20 > 18) {
            System.out.println("20 is greater than 18");
        }
        // if-else
        if (time < 18) {
            System.out.println("Good day.");
        } else {
            System.out.println("Good evening.");
        }
        // else-if ladder
        time = 22;
        if (time < 10) {
            System.out.println("Good morning.");
        } else if (time < 18) {
            System.out.println("Good day.");
        } else {
            System.out.println("Good night.");
        }
        // even or odd with the ternary operator
        int n = 7;
        String type = (n % 2 == 0) ? "even" : "odd";
        System.out.println(n + " is " + type);
    }
}
