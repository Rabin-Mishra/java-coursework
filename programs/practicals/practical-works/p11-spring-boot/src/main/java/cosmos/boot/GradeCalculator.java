package cosmos.boot;

// An abstraction: the service depends on THIS interface, not on a concrete class
public interface GradeCalculator {
    String grade(int marks);
}
