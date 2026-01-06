package com.casasbahia.desafio.vendedores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class DesafioBackendVendedoresApplication {
	public static void main(String[] args) {
		SpringApplication.run(DesafioBackendVendedoresApplication.class, args);
	}
}