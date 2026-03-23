package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MiPrimerApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(MiPrimerApiApplication.class, args);
		System.out.println("API de Contactos corriendo");
	}

}