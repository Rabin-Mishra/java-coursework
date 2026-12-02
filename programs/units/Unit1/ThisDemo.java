public class ThisDemo {
    private String name;
    private int marks;

    ThisDemo(String name) {
        this.name = name;                  // use 1: field vs parameter
    }
    ThisDemo() {
        this("Guest");                     // use 2: call another constructor
    }
    ThisDemo addMarks(int m) {
        this.marks += m;
        return this;                       // use 4: return current object (chaining)
    }
    void print() {
        Printer.show(this);                // use 3: pass current object
    }

    static class Printer {
        static void show(ThisDemo t) {
            System.out.println(t.name + " has " + t.marks + " marks");
        }
    }

    public static void main(String[] args) {
        new ThisDemo("Gita").addMarks(30).addMarks(25).addMarks(20).print();
        new ThisDemo().print();
    }
}
