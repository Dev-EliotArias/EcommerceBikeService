package com.EcommerceBikeMain;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;

@SpringBootApplication
@OpenAPIDefinition(info = @io.swagger.v3.oas.annotations.info.Info(title = "Ecommerce Bike API", version = "1.0", description = "API para la gestión de un ecommerce de bicicletas"))
public class EcommerceBikeServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceBikeServiceApplication.class, args);
	}

}
