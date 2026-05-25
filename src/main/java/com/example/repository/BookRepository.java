package com.example.demo.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Book;

@Repository
public interface BookRepository extends CrudRepository<Book, Integer> {
	
	// Custom query methods
	List<Book> findByBookName(String bookName);
	
	List<Book> findByAuthor(String author);
}
