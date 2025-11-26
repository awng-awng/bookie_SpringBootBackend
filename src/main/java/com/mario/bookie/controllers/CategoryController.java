package com.mario.bookie.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mario.bookie.dtos.CategoryDto;
import com.mario.bookie.dtos.Message;
import com.mario.bookie.models.Category;
import com.mario.bookie.services.CategoryService;
import com.mario.bookie.services.ImageService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/cats")
@AllArgsConstructor
public class CategoryController {

	@Autowired
	private final CategoryService cateService;

	@Autowired
	private final ImageService imgService;

	@CrossOrigin(origins = "http://localhost:4000")
	@GetMapping
	public ResponseEntity<List<Category>> allCategories() {
		List<Category> cate = cateService.allCategory();
		return new ResponseEntity<>(cate, HttpStatus.OK);
	}

	@CrossOrigin(origins = "http://localhost:4000")
	@GetMapping("/{id}")
	public ResponseEntity<Category> getCategoryByID(@PathVariable Integer id) {
		Category cate = cateService.getById(id);
		return ResponseEntity.ok(cate);
	}

//	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//	public ResponseEntity<Message> addCategory(@RequestPart(value = "file") MultipartFile file, @RequestParam String name) {
//		Category cate = new Category();
//		cate.setName(name);
//		cate.setImage(imgService.saveFile(file));
//		cateService.addCategory(cate);
//		Message msg = new Message("Categort Saved!", HttpStatus.OK);
//		return ResponseEntity.ok(msg);
//	}
	
	@CrossOrigin(origins = "http://localhost:4000")
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> addCategory(@Valid @ModelAttribute CategoryDto cateDto,BindingResult result) {
		if(result.hasErrors()) {
			Map<String, String> errors = new HashMap<>();
			result.getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
			return ResponseEntity.badRequest().body(errors);
		}
		if(cateDto.getFile().isEmpty()) {
	        return ResponseEntity.badRequest()
	                .body(new Message("Image is required!", HttpStatus.BAD_REQUEST));
	    }
		Category cate = new Category();
		cate.setName(cateDto.getName());
		cate.setImage(imgService.saveFile(cateDto.getFile()));
		
		cateService.addCategory(cate);
		Message msg = new Message("Categort Saved!", HttpStatus.OK);
		return ResponseEntity.ok(msg);
	}

//	@PatchMapping("/{id}")
//	public ResponseEntity<Message> updateCategory(@PathVariable Integer id, @RequestPart(value = "file") MultipartFile file,
//			@RequestParam String name) {
//		Category cate = cateService.getById(id);
//		cate.setName(name);
//		cate.setImage(imgService.saveFile(file));
//		cateService.updateCategory(cate);
//		Message msg =  new Message("Category Updated!", HttpStatus.OK);
//		return ResponseEntity.ok(msg);
//	}
	
	@CrossOrigin(origins = "http://localhost:4000")
	@PatchMapping("/{id}")
	public ResponseEntity<?> updateCategory(@PathVariable Integer id,@Valid @ModelAttribute CategoryDto cateDto, BindingResult result) {
		
		if(result.hasErrors()) {
			Map<String, String> errors = new HashMap<>();
			result.getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
			return ResponseEntity.badRequest().body(errors);
		}
		if(cateDto.getFile().isEmpty()) {
			return ResponseEntity.badRequest().body(new Message("Image is required!", HttpStatus.BAD_REQUEST));
		}
		
		Category cate = cateService.getById(id);
		if(cateDto.getName() != null) cate.setName(cateDto.getName());
		if(cateDto.getFile() != null && !cateDto.getFile().isEmpty()) {
			cate.setImage(imgService.saveFile(cateDto.getFile()));
		}
		cateService.updateCategory(cate);
		Message msg =  new Message("Category Updated!", HttpStatus.OK);
		return ResponseEntity.ok(msg);
	}

	@CrossOrigin(origins = "http://localhost:4000")
	@DeleteMapping("/{id}")
	public ResponseEntity<Message> deleteCategory(@PathVariable Integer id) {
		cateService.deleteCategory(id);
		Message msg = new Message("Category Deleted!", HttpStatus.OK);
		return ResponseEntity.ok(msg);
	}
}
