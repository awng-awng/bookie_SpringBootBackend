package com.mario.bookie.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mario.bookie.exceptions.BookNotFoundException;
import com.mario.bookie.models.Book;
import com.mario.bookie.repos.BookRepo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BookService {
	@Autowired
	private final BookRepo bookRepo;
	
	public List<Book> allBook(){
		return bookRepo.findAll();
	}
	
	public Book getById(Long id) {
		return bookRepo.findById(id).orElseThrow(() -> new BookNotFoundException("BookID not found!"));
	}
	
	public void addBook(Book book) {
		bookRepo.save(book);
	}
	
	public void updateBook(Book book) {
		bookRepo.save(book);
	}
	
	public void deleteBook(Long id) {
		Book book = getById(id);
		bookRepo.deleteById(book.getId());
	}
	
}
