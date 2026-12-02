// Step 1: create the exception class
class InvalidAgeException extends Exception {            // checked
    public InvalidAgeException(String message) {
        super(message);                                  // pass message to Exception
    }
}

public class InvalidAgeDemo {
    // Step 2: throw it; declare with throws (checked)
    static void validate(int age) throws InvalidAgeException {
        if (age < 18)
            throw new InvalidAgeException("Age " + age + " is below 18, not eligible to vote");
        System.out.println("Age " + age + ": welcome to vote");
    }
    // Step 3: catch it
    public static void main(String[] args) {
        int[] ages = {25, 16};
        for (int age : ages) {
            try {
                validate(age);
            } catch (InvalidAgeException e) {
                System.out.println("Caught: " + e.getMessage());
            }
        }
        System.out.println("rest of the code...");
    }
}
