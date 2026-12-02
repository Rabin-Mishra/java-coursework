class Student {
    int rollNo;
    String name;
    double cgpa;           // not assigned -> default 0.0
}

public class References {
    public static void main(String[] args) {
        int marks = 85;                 // primitive: value stored directly
        Student s1 = new Student();     // s1 holds a reference (address)
        s1.rollNo = 101;
        s1.name = "Aarav";

        Student s2 = s1;                // copies the REFERENCE, not the object
        s2.name = "Aarav Sharma";       // change through s2 ...

        System.out.println(s1.name);    // ... is visible through s1
        System.out.println(s1 == s2);   // same object?
        System.out.println("cgpa default = " + s1.cgpa + ", marks = " + marks);

        Student s3 = new Student();     // a brand-new object
        System.out.println(s1 == s3);
        s1 = null; s2 = null;           // first object now unreachable -> eligible for GC
    }
}
