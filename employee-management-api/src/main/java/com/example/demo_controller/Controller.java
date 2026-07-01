package com.example.demo_controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Controller {
	
	@GetMapping("/hello")
	public String getMessage() {
		return "Hello, Good Evening !";
		
	}
	

}
