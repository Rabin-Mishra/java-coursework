package cosmos.boot;

public class StudentNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public StudentNotFoundException(long id) {
        super("Student " + id + " not found");
    }
}
