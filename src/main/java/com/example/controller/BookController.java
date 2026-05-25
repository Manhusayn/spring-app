package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
@Validated
public class BookController {
	
	@Autowired 
	private BookService service;
	
	// Create a new book
	@PostMapping(consumes = "application/json", produces = "application/json")
	public ResponseEntity<?> createBook(@Valid @RequestBody Book book) {
		try {
			Book savedBook = service.addBook(book);
			return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
		} catch(Exception ex) {
			return new ResponseEntity<>("Failed to store the book: " + ex.getMessage(), 
					HttpStatus.BAD_REQUEST);
		}
	}
	
	// Get all books
	@GetMapping(produces = "application/json")
	public ResponseEntity<List<Book>> getAllBooks() {
		List<Book> books = service.fetchBooks();
		if (books.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(books, HttpStatus.OK);
	}
	
	// Get book by ID
	@GetMapping(value = "/{id}", produces = "application/json")
	public ResponseEntity<?> getBookById(@PathVariable Integer id) {
		Optional<Book> book = service.getBookById(id);
		if (book.isPresent()) {
			return new ResponseEntity<>(book.get(), HttpStatus.OK);
		}
		return new ResponseEntity<>("Book not found with id: " + id, HttpStatus.NOT_FOUND);
	}
	
	// Update a book
	@PutMapping(value = "/{id}", consumes = "application/json", produces = "application/json")
	public ResponseEntity<?> updateBook(@PathVariable Integer id, 
			@Valid @RequestBody Book bookDetails) {
		try {
			Book updatedBook = service.updateBook(id, bookDetails);
			return new ResponseEntity<>(updatedBook, HttpStatus.OK);
		} catch(RuntimeException ex) {
			return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
		} catch(Exception ex) {
			return new ResponseEntity<>("Failed to update book: " + ex.getMessage(), 
					HttpStatus.BAD_REQUEST);
		}
	}
	
	// Delete a book
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteBook(@PathVariable Integer id) {
		if (service.deleteBook(id)) {
			return new ResponseEntity<>("Book deleted successfully", HttpStatus.OK);
		}
		return new ResponseEntity<>("Book not found with id: " + id, HttpStatus.NOT_FOUND);
	}
	
	// Search books by name
	@GetMapping(value = "/search/name", produces = "application/json")
	public ResponseEntity<List<Book>> getBooksByName(@RequestParam String bookName) {
		List<Book> books = service.findByBookName(bookName);
		if (books.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(books, HttpStatus.OK);
	}
	
	// Search books by author
	@GetMapping(value = "/search/author", produces = "application/json")
	public ResponseEntity<List<Book>> getBooksByAuthor(@RequestParam String author) {
		List<Book> books = service.findByAuthor(author);
		if (books.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(books, HttpStatus.OK);
	}
}
