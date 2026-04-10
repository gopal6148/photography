package com.example.photography_booking.controlle;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.photography_booking.entity.Gallery;
import com.example.photography_booking.repositry.PhotoRepo;

@CrossOrigin("*")
@RestController
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private PhotoRepo photoRepo;
	
	@PostMapping("/upload")
    public String upload(@RequestParam MultipartFile file,
                         @RequestParam String category) throws Exception {

        String folder = "uploads/";
        File dir = new File(folder);
        if (!dir.exists()) dir.mkdirs();

        String fileName = UUID.randomUUID() + file.getOriginalFilename();
        Path path = Paths.get(folder + fileName);

        Files.copy(file.getInputStream(), path);

        Gallery photo = new Gallery();
        photo.setImageUrl("uploads/" + fileName);
        photo.setCategory(category);

        photoRepo.save(photo);

        return "Uploaded";
    }

}
