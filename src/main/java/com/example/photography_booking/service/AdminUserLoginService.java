   package com.example.photography_booking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.photography_booking.entity.AdminUserLogin;
import com.example.photography_booking.repositry.UserRegisterLoginRepositry;

@Service
public class AdminUserLoginService {
	
	@Autowired
	private UserRegisterLoginRepositry urlRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	public AdminUserLogin register(AdminUserLogin adminUser) {
		adminUser.setPassword(passwordEncoder.encode(adminUser.getPassword()));
		adminUser.setRole(adminUser.getRole().toUpperCase());
		return urlRepo.save(adminUser);
	}

	public void login(AdminUserLogin request) {
		AdminUserLogin user = urlRepo.findByUserName(request.getUserName())
				.orElseThrow(()-> new RuntimeException("User Not Found"));
		
		if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid Password");
		}
		if (!user.getRole().equals(request.getRole().toUpperCase())) {
			throw new RuntimeException("This not your role");
		}
		
	}

	

}
