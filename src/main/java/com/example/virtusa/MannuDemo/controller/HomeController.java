package com.example.virtusa.MannuDemo.controller;

import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties.Apiversion.Use;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.virtusa.MannuDemo.entity.User;

@RestController
public class HomeController {
	
	@GetMapping("/user")
	public ResponseEntity<User> getUser(){
		User user=new User(101,"mannu");
		
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}

}
