package cosmos.boot;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Business logic layer. Its two dependencies arrive through the constructor (DI).
@Service
public class StudentService {
    private final StudentRepository repo;
    private final GradeCalculator grades;

    public StudentService(StudentRepository repo, GradeCalculator grades) {   // no "new" anywhere!
        this.repo = repo;
        this.grades = grades;
    }

    public List<Student> all()                  { return repo.findAll(); }
    public List<Student> byProgram(String p)    { return repo.findByProgramOrderByMarksDesc(p); }

    public Student one(long id) {
        return repo.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student add(Student s) {
        s.setId(null);                          // the database assigns the id
        return repo.save(s);
    }

    @Transactional                              // read + change + save as ONE transaction
    public Student updateMarks(long id, int marks) {
        Student s = one(id);
        s.setMarks(marks);
        return repo.save(s);
    }

    public void delete(long id) {
        if (!repo.existsById(id)) throw new StudentNotFoundException(id);
        repo.deleteById(id);
    }

    public Map<String, Object> result(long id) {
        Student s = one(id);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("name", s.getName());
        r.put("marks", s.getMarks());
        r.put("grade", grades.grade(s.getMarks()));
        return r;
    }
}
