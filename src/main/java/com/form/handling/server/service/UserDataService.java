package com.form.handling.server.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.form.handling.server.entity.UserData;
import com.form.handling.server.repository.UserDataRepository;



@Service
public class UserDataService {
	
	
	@Autowired
	private UserDataRepository userDataRepository;
	
	
	public UserData saveUserData(UserData userData) {
		return userDataRepository.save(userData);
	}

}
