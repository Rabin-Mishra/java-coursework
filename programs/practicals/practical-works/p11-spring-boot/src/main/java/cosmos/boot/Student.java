package cosmos.boot;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity                                            // JPA entity -> table "student" (auto-created)
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "name is required")        // validation rules, checked by @Valid
    private String name;

    @Email(message = "email is not valid")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "program is required")
    private String program;

    @Min(value = 0, message = "marks must be 0-100")
    @Max(value = 100, message = "marks must be 0-100")
    private int marks;

    public Student() { }

    public Student(String name, String email, String program, int marks) {
        this.name = name;
        this.email = email;
        this.program = program;
        this.marks = marks;
    }

    // getters/setters: Jackson uses them to convert to and from JSON
    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }
    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }
    public String getEmail()             { return email; }
    public void setEmail(String email)   { this.email = email; }
    public String getProgram()           { return program; }
    public void setProgram(String p)     { this.program = p; }
    public int getMarks()                { return marks; }
    public void setMarks(int marks)      { this.marks = marks; }
}
