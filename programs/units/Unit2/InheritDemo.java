class Person {                         // superclass
    String name;
    void introduce() {
        System.out.println("Hi, I am " + name);
    }
}

class Student extends Person {         // subclass
    String college;
    void study() {
        System.out.println(name + " studies at " + college);
    }
}

public class InheritDemo {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Aarav";              // inherited field
        s.college = "Cosmos College";  // own field
        s.introduce();                 // inherited method
        s.study();                     // own method
        System.out.println("Parent of Student: " + Student.class.getSuperclass().getName());
        System.out.println("Parent of Person : " + Person.class.getSuperclass().getName());
    }
}
