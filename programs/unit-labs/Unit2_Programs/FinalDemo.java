final class Constants {                   // final class
    static final double PI = 3.14159;     // constant
}
// class MyConst extends Constants { }    // ERROR

class Exam {
    final int FULL_MARKS = 100;           // final variable
    final void rules() {                  // final method
        System.out.println("No mobile phones in the hall!");
    }
}
class FinalExam extends Exam {
    // void rules() { }                   // ERROR
}

public class FinalDemo {
    public static void main(String[] args) {
        FinalExam e = new FinalExam();
        // e.FULL_MARKS = 50;             // ERROR
        e.rules();
        System.out.println(e.FULL_MARKS + ", PI = " + Constants.PI);
    }
}
