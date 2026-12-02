package cosmos.boot;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// One place that turns exceptions into clean JSON error responses
@RestControllerAdvice
public class ApiErrorHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)                       // 404
    public Map<String, Object> notFound(StudentNotFoundException e) {
        Map<String, Object> body = new LinkedHashMap<>();       // keeps the key order
        body.put("status", 404);
        body.put("error", e.getMessage());
        return body;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)                     // 400
    public Map<String, Object> invalid(MethodArgumentNotValidException e) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", 400);
        e.getBindingResult().getFieldErrors()
                .forEach(f -> body.put(f.getField(), f.getDefaultMessage()));
        return body;
    }
}
