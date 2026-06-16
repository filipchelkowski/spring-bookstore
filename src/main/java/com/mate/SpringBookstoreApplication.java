package com.mate;

import com.mate.model.Book;
import com.mate.service.BookService;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBookstoreApplication {

    public static void main(String[] args) {

        SpringApplication.run(SpringBookstoreApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(BookService bookService) {
        return args -> {
            Book cleanCode = new Book();
            cleanCode.setTitle("Clean Code");
            cleanCode.setAuthor("Robert C. Martin");
            cleanCode.setIsbn("9780132350884");
            cleanCode.setPrice(BigDecimal.valueOf(39.99));
            cleanCode.setDescription("A handbook of agile software craftsmanship.");
            cleanCode.setCoverImage("https://example.com/clean-code.jpg");

            Book effectiveJava = new Book();
            effectiveJava.setTitle("Effective Java");
            effectiveJava.setAuthor("Joshua Bloch");
            effectiveJava.setIsbn("9780134685991");
            effectiveJava.setPrice(BigDecimal.valueOf(45.50));
            effectiveJava.setDescription("Best practices for the Java platform.");
            effectiveJava.setCoverImage("https://example.com/effective-java.jpg");

            bookService.save(cleanCode);
            bookService.save(effectiveJava);

            bookService.findAll().forEach(System.out::println);
        };

    }

}
