class Student {
    // ---- state (fields) ----
    int rollNo;
    String name;
    String faculty;
    double cgpa;

    // ---- behaviour (methods) ----
    void enroll(int r, String n, String f) {
        rollNo = r; name = n; faculty = f;
    }
    void updateCgpa(double newCgpa) {
        cgpa = newCgpa;
    }
    void display() {
        System.out.println(rollNo + " | " + name + " | " + faculty + " | CGPA " + cgpa);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();          // object 1
        Student s2 = new Student();          // object 2
        Student s3 = new Student();          // object 3

        s1.enroll(101, "Aarav", "IT");       s1.updateCgpa(3.72);
        s2.enroll(102, "Sita", "Computer");  s2.updateCgpa(3.91);
        s3.enroll(103, "Bikash", "Software");s3.updateCgpa(3.40);

        s1.display(); s2.display(); s3.display();
    }
}
