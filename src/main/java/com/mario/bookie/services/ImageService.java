package com.mario.bookie.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ImageService {
	private static final String UPLOAD_DIR = "src/main/resources/static/images/";//uploads/images/
	
	public String saveFile(MultipartFile file) {
		try {
			Path uploadPath = Paths.get(UPLOAD_DIR);
			if(!Files.exists(uploadPath)){
				Files.createDirectories(uploadPath);
			}
			String filename = System.currentTimeMillis() + "-" + file.getOriginalFilename();
			
			Path filePath = uploadPath.resolve(filename);
			Files.copy(file.getInputStream(), filePath);
			return filename;
		}catch(IOException e) {
			System.out.println("File save error : " + e.getMessage());
			return null;
		}
	}
}
