package org.example.apianalysis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ApiAnalysisApplication {
	public static void main(String[] args) {
		SpringApplication.run(ApiAnalysisApplication.class, args);
	}

	@GetMapping("/")
	public String index() {
		return "Welcome to the API Analysis Application";
	}
}


