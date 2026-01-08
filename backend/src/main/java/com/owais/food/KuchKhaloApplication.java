package com.owais.food;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Main application class for Khana Khalo - Food Delivery Platform
 *
 * This class serves as:
 * - The entry point of the Spring Boot application (@SpringBootApplication)
 * - A simple REST controller for health check / root endpoint
 */
@SpringBootApplication
@RestController
public class KuchKhaloApplication {

	/**
	 * Root endpoint for health check or basic welcome message.
	 * Returns a simple JSON response instead of redirecting to HTML (better for APIs).
	 *
	 * Access: http://localhost:8000/
	 */
	@GetMapping("/")
	public String home() {
		return "Welcome to Khana Khalo API! 🍲 The backend is running successfully.";
	}

	/**
	 * Alternative health check endpoint (common convention)
	 * Access: http://localhost:8000/health or /actuator/health (if actuator added later)
	 */
	@GetMapping("/health")
	public String health() {
		return "UP";
	}

	/**
	 * Main method - entry point of the application
	 */
	public static void main(String[] args) {
		SpringApplication.run(KuchKhaloApplication.class, args);
	}
}