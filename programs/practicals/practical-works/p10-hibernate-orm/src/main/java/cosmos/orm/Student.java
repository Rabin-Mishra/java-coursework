package cosmos.orm;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "hb_student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, unique = true, length = 80)
    private String email;

    private int marks;

    // MANY students belong to ONE department -> foreign key column dept_id
    @ManyToOne(fetch = FetchType.LAZY)            // loaded only when needed
    @JoinColumn(name = "dept_id")
    private Department department;

    protected Student() { }

    public Student(String name, String email, int marks) {
        this.name = name;
        this.email = email;
        this.marks = marks;
    }

    public Long getId()                    { return id; }
    public String getName()                { return name; }
    public String getEmail()               { return email; }
    public int getMarks()                  { return marks; }
    public void setMarks(int marks)        { this.marks = marks; }
    public Department getDepartment()      { return department; }
    void setDepartment(Department d)       { this.department = d; }

    @Override
    public String toString() {                    // does NOT touch the lazy department
        return String.format("#%d %-7s %-22s %3d", id, name, email, marks);
    }
}
