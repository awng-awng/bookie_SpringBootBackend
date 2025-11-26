package com.mario.bookie.dtos;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryDto {
	
	@NotBlank(message = "Name id Required!")
	private String name;
	
	private MultipartFile file;
}
