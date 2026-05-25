package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;

@Service
public class BookService {
	
	@Autowired
	private BookRepository repo;
	
	public Book addBook(Book book) {
		try {
			return repo.save(book);
		} catch(Exception ex) {
			ex.printStackTrace();
			throw new RuntimeException("Failed to add book: " + ex.getMessage());
		}
	}
	
	public List<Book> fetchBooks() {
		return (List<Book>) repo.findAll();
	}
	
	public Optional<Book> getBookById(Integer id) {
		return repo.findById(id);
	}
	
	public Book updateBook(Integer id, Book bookDetails) {
		Optional<Book> existingBook = repo.findById(id);
		if (existingBook.isPresent()) {
			Book book = existingBook.get();
			book.setBookName(bookDetails.getBookName());
			book.setAuthor(bookDetails.getAuthor());
			return repo.save(book);
		}
		throw new RuntimeException("Book not found with id: " + id);
	}
	
	public boolean deleteBook(Integer id) {
		try {
			if (repo.existsById(id)) {
				repo.deleteById(id);
				return true;
			}
			return false;
		} catch(Exception ex) {
			ex.printStackTrace();
			return false;
		}
	}
	
	public List<Book> findByBookName(String bookName) {
		return repo.findByBookName(bookName);
	}
	
	public List<Book> findByAuthor(String author) {
		return repo.findByAuthor(author);
	}
}
