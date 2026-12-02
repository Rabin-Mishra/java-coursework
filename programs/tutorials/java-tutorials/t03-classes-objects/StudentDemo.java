// Creates and uses Student objects
public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Aarav", 82.5);   // object 1
        Student s2 = new Student(2, "Bina");          // object 2 (marks = 0)
        s2.setMarks(67);                              // call a method

        Student s3 = s1;                              // NOT a new object: same reference

        System.out.println(s1);                       // calls toString()
        System.out.println(s2);
        System.out.println("s1 == s3 ? " + (s1 == s3));
        System.out.println("Objects created: " + Student.getCount());

        try {
            s2.setMarks(150);                         // invalid -> exception
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
