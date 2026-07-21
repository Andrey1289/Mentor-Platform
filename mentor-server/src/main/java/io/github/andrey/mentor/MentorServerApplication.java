package io.github.andrey.mentor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Mentor Server application.
 */
@SpringBootApplication
public class MentorServerApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                MentorServerApplication.class,
                args
        );
    }
}