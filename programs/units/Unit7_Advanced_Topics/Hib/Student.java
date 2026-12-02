package cosmos.orm;

import jakarta.persistence.*;

@Entity                                        // class <-> table
@Table(name = "hb_student")
public class Student {
    @Id                                        // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 50)
    private String name;
    private String program;                    // column "program"
    private int marks;                         // column "marks"

    public Student() { }                       // required by Hibernate

    public Student(String name, String program, int marks) {
        this.name = name;
        this.program = program;
        this.marks = marks;
    }
    public int getId()          { return id; }
    public String getName()     { return name; }
    public String getProgram()  { return program; }
    public int getMarks()       { return marks; }
    public void setMarks(int m) { this.marks = m; }

    @Override
    public String toString() {
        return id + " " + name + " (" + program + ") " + marks;
    }
}
