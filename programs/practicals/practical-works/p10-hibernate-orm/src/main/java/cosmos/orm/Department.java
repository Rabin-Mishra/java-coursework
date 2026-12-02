package cosmos.orm;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity                                           // this class <-> table hb_department
@Table(name = "hb_department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 40)
    private String name;

    // ONE department has MANY students. "department" = the field in Student that owns the link.
    // cascade ALL: saving (or deleting) a department also saves (or deletes) its students.
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Student> students = new ArrayList<>();

    protected Department() { }                    // Hibernate needs a no-arg constructor

    public Department(String name) {
        this.name = name;
    }

    // keep BOTH sides of the relationship in sync
    public void addStudent(Student s) {
        students.add(s);
        s.setDepartment(this);
    }

    public Long getId()               { return id; }
    public String getName()           { return name; }
    public List<Student> getStudents() { return students; }
}
