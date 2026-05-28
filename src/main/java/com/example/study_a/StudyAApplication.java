package com.example.study_a;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class StudyAApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudyAApplication.class, args);
    }

}
