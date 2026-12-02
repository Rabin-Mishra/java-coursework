final class Constants {                   // final class
    static final double PI = 3.14159;     // constant
    private Constants() { }               // no objects needed
}
// class MyConst extends Constants { }    // ERROR: cannot inherit from final Constants

class Exam {
    final int FULL_MARKS = 100;           // final variable
    final int passMarks;                  // BLANK final: set in constructor
    Exam(int pass) { passMarks = pass; }

    final void rules() {                  // final method
        System.out.println("No mobile phones in the hall!");
    }
}
class FinalExam extends Exam {
    FinalExam() { super(45); }
    // void rules() { }                   // ERROR: overridden method is final
}

public class FinalDemo {
    public static void main(String[] args) {
        FinalExam e = new FinalExam();
        // e.FULL_MARKS = 50;             // ERROR: cannot assign a value to final variable
        e.rules();                        // final method IS inherited
        System.out.println(e.FULL_MARKS + ", pass = " + e.passMarks + ", PI = " + Constants.PI);

        final int[] marks = {70, 80};
        marks[0] = 99;                    // object can change
        // marks = new int[3];            // reference cannot
        System.out.println("marks[0] = " + marks[0]);
    }
}
