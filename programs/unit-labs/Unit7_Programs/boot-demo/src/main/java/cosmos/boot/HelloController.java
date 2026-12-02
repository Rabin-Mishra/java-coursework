package cosmos.boot;

import org.springframework.web.bind.annotation.*;

@RestController                       // return values -> response body
public class HelloController {

    @GetMapping("/hello")             // GET /hello?name=Sita
    public String hello(
            @RequestParam(defaultValue = "Guest") String name) {
        return "Hello, " + name + "! from Spring Boot";
    }
}
