package com.serviceA.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class TestController {

	@Value("${file.upload.path}")
	private String uploadPath;

	@GetMapping("/hello-point")
	public String helloRequest() {
		return "in working condition..........";
	}

	@PostMapping("/greet/{name}")
	public String greetRequest(@PathVariable String name) {
		return "hello " + name;
	}

	@GetMapping("/create")
	public ResponseEntity<String> createFile() {
		try {
			Path directory = Paths.get(uploadPath);
			Files.createDirectories(directory);

			Path filePath = directory.resolve("test.txt");

			Files.writeString(filePath, "This is a test file", StandardOpenOption.CREATE,
					StandardOpenOption.TRUNCATE_EXISTING);

			return ResponseEntity.ok("Saved at: " + filePath.toAbsolutePath());

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}

}
