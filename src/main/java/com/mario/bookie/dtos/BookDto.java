package com.mario.bookie.dtos;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class BookDto {
	
	@NotBlank(message = "Title is Required!")
	private String title;
	
	@NotBlank(message = "Author is Required!")
	private String author;
	
	@NotBlank(message = "PublicDate is Required!")
	private String publicdate;
	
	@NotBlank(message = "Description is Required!")
	private String description;
	
	private MultipartFile file;
	
	@Positive(message = "Price must be greater than Zero!")
	@NotNull(message = "Price is required!")
	private Double price;
	
	@NotNull(message = "Stock is Required!")
	@Min(value = 0, message = "Stock is not Negative Number!")
	private Integer stock;
	private Integer cateId;
}
