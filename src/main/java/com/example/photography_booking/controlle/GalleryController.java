package com.example.photography_booking.controlle;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.photography_booking.entity.Gallery;
import com.example.photography_booking.service.GalleryService;

@CrossOrigin("*")
@RestController
@RequestMapping("/gallery")
public class GalleryController {
	
	@Autowired
	private GalleryService gallerySer;
	
	@GetMapping("/{category}")
	public List<Gallery> getGallery(@PathVariable String category) {
		return gallerySer.getGallery(category);
	}

}
