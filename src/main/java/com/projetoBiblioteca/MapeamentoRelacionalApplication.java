package com.projetoBiblioteca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.projetoBiblioteca")
public class MapeamentoRelacionalApplication {

    public static void main(String[] args) {
        SpringApplication.run(MapeamentoRelacionalApplication.class, args);
    }
}