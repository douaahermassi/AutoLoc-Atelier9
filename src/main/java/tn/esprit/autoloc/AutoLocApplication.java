package tn.esprit.autoloc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AutoLocApplication {
    public static void main(String[] args) {
        System.setProperty("server.port", "8085");
        SpringApplication.run(AutoLocApplication.class, args);
    }
}