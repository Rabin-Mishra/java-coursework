package cosmos.boot;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// NO implementation class: Spring Data creates one at start-up.
// Inherited for free: save, findById, findAll, existsById, deleteById, count ...
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByProgramOrderByMarksDesc(String program);   // query built from the NAME

    List<Student> findByMarksGreaterThanEqual(int marks);
}
