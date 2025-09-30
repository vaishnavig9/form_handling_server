package com.form.handling.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.form.handling.server.entity.UserData;
import com.form.handling.server.service.UserDataService;

@RestController
@RequestMapping("/api")
public class UserDataController {
	
	
	@Autowired
	private UserDataService userDataService;
	
	@PostMapping("/saveData")
	@CrossOrigin(origins="*")
	
	public UserData saveData (@RequestBody UserData userData) {
		return userDataService.saveUserData(userData);
	
	}
}
	
	  


