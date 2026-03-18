package com.example.boot_rest_api.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

	@PostMapping
	public void insert() {

	}

	@DeleteMapping
	public void delete() {

	}

	@PutMapping
	public void update() {

	}

	@GetMapping
	public void fetch() {

	}
	
}
