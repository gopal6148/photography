package com.example.photography_booking.controlle;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.photography_booking.entity.AdminUserLogin;
import com.example.photography_booking.service.AdminUserLoginService;

@RestController
@RequestMapping("/user/admin")
public class UserAdminController {
	
	@Autowired
	private AdminUserLoginService auService;
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody AdminUserLogin adminUser) {
		auService.register(adminUser);
		return ResponseEntity.ok("User Registered Successfully");
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody AdminUserLogin aul) {
		auService.login(aul);
		return ResponseEntity.ok("User Login succefully");
	}

}
