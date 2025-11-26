package com.mario.bookie.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mario.bookie.models.Book;

@Repository
public interface BookRepo extends JpaRepository<Book, Long> {

}
