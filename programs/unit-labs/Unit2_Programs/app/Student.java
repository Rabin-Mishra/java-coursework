package app;
import school.Person;

public class Student extends Person {
    void show() {
        System.out.println(name);    // OK: protected
        System.out.println(age);     // OK: public
        // System.out.println(city); // ERROR: default
        // System.out.println(pin);  // ERROR: private
    }
    public static void main(String[] args) {
        new Student().show();
    }
}
