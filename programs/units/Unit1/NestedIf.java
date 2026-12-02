public class NestedIf {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);
        int largest;
        if (a > b) {
            if (a > c) largest = a;      // nested if
            else       largest = c;
        } else {
            if (b > c) largest = b;
            else       largest = c;
        }
        System.out.println("Largest of " + a + ", " + b + ", " + c + " is " + largest);

        // nested if for eligibility
        int age = 20; double cgpa = 3.2;
        if (age >= 18) {
            if (cgpa >= 3.0) System.out.println("Eligible for scholarship");
            else             System.out.println("Adult, but CGPA too low");
        } else {
            System.out.println("Not an adult");
        }
    }
}
