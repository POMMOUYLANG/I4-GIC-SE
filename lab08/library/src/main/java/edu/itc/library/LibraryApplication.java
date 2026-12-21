package edu.itc.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

@SpringBootApplication
@ComponentScan(
        basePackages = "edu.itc.library",
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "edu\\.itc\\.library\\.legacy\\..*"
        )
)
public class LibraryApplication {
    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }
}
