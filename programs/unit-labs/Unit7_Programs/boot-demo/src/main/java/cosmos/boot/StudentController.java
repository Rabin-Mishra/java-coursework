package cosmos.boot;

import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;                 // injected by Spring
    }

    @GetMapping                           // GET  /api/students
    public List<Student> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")                  // GET  /api/students/1
    public ResponseEntity<Student> one(@PathVariable int id) {
        return repo.findById(id)
                   .map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/top")                   // GET  /api/students/top?min=80
    public List<Student> top(@RequestParam int min) {
        return repo.findByMarksGreaterThanEqual(min);
    }

    @PostMapping                          // POST /api/students  (JSON)
    @ResponseStatus(HttpStatus.CREATED)
    public Student add(@RequestBody Student s) {
        return repo.save(s);
    }

    @PutMapping("/{id}")                  // PUT  /api/students/1
    public ResponseEntity<Student> update(@PathVariable int id,
                                          @RequestBody Student s) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        s.setId(id);
        return ResponseEntity.ok(repo.save(s));
    }

    @DeleteMapping("/{id}")               // DELETE /api/students/1
    public ResponseEntity<Void> delete(@PathVariable int id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
