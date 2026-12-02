package cosmos.boot;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// REST API: the web layer only translates HTTP <-> service calls.
// Returned objects are converted to JSON automatically.
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {        // constructor injection
        this.service = service;
    }

    @GetMapping                                       // GET /api/students?program=BE IT
    public List<Student> list(@RequestParam(required = false) String program) {
        return program == null ? service.all() : service.byProgram(program);
    }

    @GetMapping("/{id}")                                        // GET /api/students/1
    public Student one(@PathVariable long id) {
        return service.one(id);
    }

    @GetMapping("/{id}/result")                                 // GET /api/students/1/result
    public Map<String, Object> result(@PathVariable long id) {
        return service.result(id);
    }

    @PostMapping                                                // POST /api/students  (JSON body)
    @ResponseStatus(HttpStatus.CREATED)
    public Student add(@Valid @RequestBody Student s) {
        return service.add(s);
    }

    @PatchMapping("/{id}/marks")                      // PATCH /api/students/1/marks?value=95
    public Student updateMarks(@PathVariable long id, @RequestParam int value) {
        return service.updateMarks(id, value);
    }

    @DeleteMapping("/{id}")                                     // DELETE /api/students/1
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        service.delete(id);
    }
}
