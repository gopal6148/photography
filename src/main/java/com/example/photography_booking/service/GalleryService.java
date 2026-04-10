package com.example.photography_booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.photography_booking.entity.Gallery;
import com.example.photography_booking.repositry.PhotoRepo;

@Service
public class GalleryService {
	
	@Autowired
	private PhotoRepo photoRepo;
	
	public List<Gallery> getGallery(String category) {
		return photoRepo.findByCategoryAndUserIsNull(category);
	}

}
