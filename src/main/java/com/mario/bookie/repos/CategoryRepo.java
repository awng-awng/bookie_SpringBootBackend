package com.mario.bookie.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mario.bookie.models.Category;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Integer>{

}
