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

import com.mario.bookie.dtos.BookDto;
import com.mario.bookie.dtos.Message;
import com.mario.bookie.models.Book;
import com.mario.bookie.services.BookService;
import com.mario.bookie.services.CategoryService;
import com.mario.bookie.services.ImageService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/books")
public class BookController {
	@Autowired
	private final BookService bookService;     
	
	@Autowired
	private final CategoryService cateService;
	
	@Autowired
	private final ImageService imgService;
	
	
	@CrossOrigin(origins = "http://localhost:4000")
	@GetMapping
	public ResponseEntity<List<Book>> allBooks() {
		List<Book> book = bookService.allBook();
		return ResponseEntity.ok(book);
	}
	
	
	@CrossOrigin(origins = "http://localhost:4000")
	@GetMapping("/{id}")
	public ResponseEntity<Book> getBookById(@PathVariable Long id) {
		Book book = bookService.getById(id);
		return ResponseEntity.ok(book);
	}
	
//	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//	public ResponseEntity<Message> addBook(@RequestPart(value="file") MultipartFile file,  
//			@RequestParam String title,
//			@RequestParam String author,
//			@RequestParam String publicdate,
//			@RequestParam String description,
//			@RequestParam double price,
//			@RequestParam Integer stock,
//			@RequestParam Integer cateId) {
//		
//		Book book = new Book();
//		book.setTitle(title);
//		book.setAuthor(author);
//		book.setPublicdate(publicdate);
//		book.setDescription(description);
//		book.setPrice(price);
//		book.setStock(stock);
//		book.setCategory(cateService.getById(cateId));
//		book.setImage(imgService.saveFile(file));
//		
//		bookService.addBook(book);
//		Message msg = new Message("Book Saved!", HttpStatus.OK);
//		return ResponseEntity.ok(msg);
//	}
	
	
	@CrossOrigin(origins = "http://localhost:4000")
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> addBook(@Valid @ModelAttribute  BookDto bookDto, BindingResult result) {
		
		if(result.hasErrors()) {
			Map<String, String> errors = new HashMap<>();
			result.getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
			return ResponseEntity.badRequest().body(errors);
		}
		if(bookDto.getFile().isEmpty()) {
			return ResponseEntity.badRequest().body(new Message("Image is Required!", HttpStatus.BAD_REQUEST));
		}
		
		Book book = new Book();
		book.setTitle(bookDto.getTitle());
		book.setAuthor(bookDto.getAuthor());
		book.setPublicdate(bookDto.getPublicdate());
		book.setDescription(bookDto.getDescription());
		book.setPrice(bookDto.getPrice());
		book.setStock(bookDto.getStock());
		book.setCategory(cateService.getById(bookDto.getCateId()));
		book.setImage(imgService.saveFile(bookDto.getFile()));
		
		bookService.addBook(book);
		Message msg = new Message("Book Saved!", HttpStatus.OK);
		return ResponseEntity.ok(msg);
	}
	
//	@PatchMapping("/{id}")
//	public ResponseEntity<Message> updateBook(
//			@PathVariable Long id,
//			@RequestPart(value="file") MultipartFile file,  
//			@RequestParam String title,
//			@RequestParam String author,
//			@RequestParam String publicdate,
//			@RequestParam String description,
//			@RequestParam double price,
//			@RequestParam Integer stock,
//			@RequestParam Integer cateId) {
//		
//		Book book = bookService.getById(id);
//		book.setTitle(title);
//		book.setAuthor(author);
//		book.setPublicdate(publicdate);
//		book.setDescription(description);
//		book.setPrice(price);
//		book.setStock(stock);
//		book.setCategory(cateService.getById(cateId));
//		book.setImage(imgService.saveFile(file));
//		bookService.updateBook(book);
//		Message msg = new Message("Book Updated!", HttpStatus.OK);
//		return ResponseEntity.ok(msg);
//	}
	
	@CrossOrigin(origins = "http://localhost:4000")
	@PatchMapping("/{id}")
	public ResponseEntity<?> updateBook(
			@PathVariable Long id, @Valid @ModelAttribute BookDto bookDto, BindingResult result) {
		
		if(result.hasErrors()) {
			Map<String, String> errors = new HashMap<>();
			result.getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
			return ResponseEntity.badRequest().body(errors);
		}
		if(bookDto.getFile().isEmpty()) {
			return ResponseEntity.badRequest().body(new Message("Image is Required!", HttpStatus.BAD_REQUEST));
		}
		
		Book book = bookService.getById(id);
		if(bookDto.getTitle() != null) book.setTitle(bookDto.getTitle());
		if(bookDto.getAuthor() != null) book.setAuthor(bookDto.getAuthor());
		if(bookDto.getPublicdate() != null) book.setPublicdate(bookDto.getPublicdate());
		if(bookDto.getDescription() != null) book.setDescription(bookDto.getDescription());
		if(bookDto.getPrice() != 0) book.setPrice(bookDto.getPrice());
		if(bookDto.getStock() != null) book.setStock(bookDto.getStock());
		book.setCategory(cateService.getById(bookDto.getCateId()));
		if(bookDto.getFile() != null && !bookDto.getFile().isEmpty()){
			book.setImage(imgService.saveFile(bookDto.getFile()));
		}
		bookService.updateBook(book);
		Message msg = new Message("Book Updated!", HttpStatus.OK);
		return ResponseEntity.ok(msg);
	}
	
	
	@CrossOrigin(origins = "http://localhost:4000")
	@DeleteMapping("/{id}")
	public ResponseEntity<Message> deleteBook(@PathVariable Long id) {
		bookService.deleteBook(id);
		Message msg = new Message("Book Deleted!", HttpStatus.OK);
		return ResponseEntity.ok(msg);
	}
	
}
