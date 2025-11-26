package com.mario.bookie.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mario.bookie.exceptions.CategoryNotFoundExeception;
import com.mario.bookie.models.Category;
import com.mario.bookie.repos.CategoryRepo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CategoryService {
	@Autowired
	private final CategoryRepo cateRepo;
	
	public List<Category> allCategory(){
		return cateRepo.findAll();
	}
	
	public Category getById(Integer id) {
		return cateRepo.findById(id).orElseThrow(() -> new CategoryNotFoundExeception("Category ID not found!"));
	}
	
	public void addCategory(Category cate) {
		cateRepo.save(cate);
	}
	
	public void updateCategory(Category category) {
		Category cate = getById(category.getId());
		if(cate != null) {
			cate.setName(category.getName());
			cateRepo.save(cate);
		}
	}
	
	public void deleteCategory(Integer id) {
		Category cate = getById(id);
		cateRepo.deleteById(cate.getId());
	}
	
}
