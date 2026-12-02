package app;

import school.Person;

public class Student extends Person {
    void show() {
        System.out.println(name);             // OK: protected (inherited)
        System.out.println(age);              // OK: public
        System.out.println(getPinHint());     // OK: public method uses private pin
        // System.out.println(city);          // ERROR: default -> other package
        // System.out.println(pin);           // ERROR: private
    }
    public static void main(String[] args) {
        new Student().show();
    }
}
