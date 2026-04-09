package be.demon.pluribus;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PluribusApplication {

    @Value("${spring.application.name}")
    private String applicationName;

    public static void main(String[] args) {
        SpringApplication.run(PluribusApplication.class, args);
    }

    @PostConstruct
    public void printPort() {
        System.out.printf("Welcome to %s\n", applicationName);
    }
}
