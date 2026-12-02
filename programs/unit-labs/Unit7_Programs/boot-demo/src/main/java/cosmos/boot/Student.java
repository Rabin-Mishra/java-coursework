package cosmos.boot;

import jakarta.persistence.*;

@Entity
@Table(name = "sb_student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String program;
    private int marks;

    public Integer getId()             { return id; }
    public void setId(Integer id)      { this.id = id; }
    public String getName()            { return name; }
    public void setName(String n)      { this.name = n; }
    public String getProgram()         { return program; }
    public void setProgram(String p)   { this.program = p; }
    public int getMarks()              { return marks; }
    public void setMarks(int m)        { this.marks = m; }
}
