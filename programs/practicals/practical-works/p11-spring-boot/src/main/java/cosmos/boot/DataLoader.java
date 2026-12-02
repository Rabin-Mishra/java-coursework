package cosmos.boot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// @Bean method: Spring calls it, and runs the returned CommandLineRunner once at start-up
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner seed(StudentRepository repo) {            // repo is injected as a parameter
        return args -> {
            repo.save(new Student("Aarav", "aarav@cosmos.edu.np", "BE IT", 78));
            repo.save(new Student("Bina", "bina@cosmos.edu.np", "BE Computer", 91));
            repo.save(new Student("Chiran", "chiran@cosmos.edu.np", "BE IT", 42));
            System.out.println(">>> Sample data loaded: " + repo.count() + " students");
        };
    }
}
