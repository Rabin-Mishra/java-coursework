package cosmos.boot;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// No implementation needed: Spring Data generates it at run time.
// Inherited: save, findById, findAll, existsById, deleteById, count ...
public interface StudentRepository
        extends JpaRepository<Student, Integer> {

    // queries derived from the method NAME
    List<Student> findByProgram(String program);

    List<Student> findByMarksGreaterThanEqual(int marks);
}
