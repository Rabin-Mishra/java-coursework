// A custom CHECKED exception: extends Exception
public class InsufficientBalanceException extends Exception {
    private static final long serialVersionUID = 1L;   // exceptions are Serializable

    public InsufficientBalanceException(String message) {
        super(message);
    }
}
