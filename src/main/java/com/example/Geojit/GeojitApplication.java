package com.example.Geojit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class GeojitApplication {

	public static void main(String[] args) {
		SpringApplication.run(GeojitApplication.class, args);
	}

}
