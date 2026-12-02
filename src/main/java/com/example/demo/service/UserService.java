package com.example.demo.service;

import com.example.demo.model.AppUser;
import com.example.demo.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	
	private final AppUserRepository appUserRepository;
	private final PasswordEncoder passwordEncoder;
	
	public UserService(AppUserRepository appUserRepository,
			           PasswordEncoder passwordEncoder) {
		this.appUserRepository=appUserRepository;
		this.passwordEncoder=passwordEncoder;
	}
	
	public AppUser registerUser(String username,String rawPassword) {
		if(appUserRepository.findByUsername(username).isPresent()) {
			throw new IllegalArgumentException("Username already exists");
		}
		
		AppUser user=new AppUser();
		user.setUsername(username);
		user.setPasswordHash(passwordEncoder.encode(rawPassword));
		return appUserRepository.save(user);
	}
}
