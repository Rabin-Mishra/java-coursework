// Immutable data carrier for one row of the student table (Java 16+ record)
public record Student(int id, String roll, String name, String program, int semester, int marks) {

    public Student {                                  // compact constructor = validation
        if (marks < 0 || marks > 100) throw new IllegalArgumentException("marks must be 0-100");
        if (semester < 1 || semester > 8) {
            throw new IllegalArgumentException("semester must be 1-8");
        }
    }

    @Override
    public String toString() {
        return String.format("%-3d %-6s %-10s %-12s %3d %5d",
                id, roll, name, program, semester, marks);
    }
}
