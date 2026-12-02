package tut;

// Plain data class with getters (JSP Expression Language reads getXxx() methods)
public class Student {
    private final int id;
    private final String name;
    private final String program;
    private final int marks;

    public Student(int id, String name, String program, int marks) {
        this.id = id;
        this.name = name;
        this.program = program;
        this.marks = marks;
    }

    public int getId()          { return id; }
    public String getName()     { return name; }
    public String getProgram()  { return program; }
    public int getMarks()       { return marks; }
}
