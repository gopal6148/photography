package com.example.photography_booking.repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.photography_booking.entity.AdminUserLogin;

public interface UserRegisterLoginRepositry extends JpaRepository<AdminUserLogin, Long>{
	public Optional<AdminUserLogin> findByUserName(String username);

}
