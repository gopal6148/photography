package com.example.photography_booking.repositry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.photography_booking.entity.AdminUserLogin;
import com.example.photography_booking.entity.Gallery;

public interface PhotoRepo extends JpaRepository<Gallery, Long>{
	List<Gallery> findByUser(AdminUserLogin user);
	List<Gallery> findByCategoryAndUserIsNull(String category);

}
