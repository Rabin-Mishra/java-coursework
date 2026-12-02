package cosmos.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// = @Configuration + @EnableAutoConfiguration + @ComponentScan
@SpringBootApplication
public class CosmosApplication {

    public static void main(String[] args) {
        // starts Spring, embedded Tomcat and our controllers
        SpringApplication.run(CosmosApplication.class, args);
    }
}
