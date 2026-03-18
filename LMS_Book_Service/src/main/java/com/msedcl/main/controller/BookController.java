package com.msedcl.main.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.msedcl.main.common.ApiResponse;
import com.msedcl.main.dto.BookRequestDTO;
import com.msedcl.main.dto.BookResponseDTO;
import com.msedcl.main.service.BookService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("bookapi")
public class BookController {

	private final BookService bookService;
	
	@PostMapping("books/addnewbook")
	public ResponseEntity<ApiResponse<BookResponseDTO>> createNewBook(@Valid @RequestBody BookRequestDTO bookRequestDTO) {
		
		BookResponseDTO bookResponseDTO = bookService.addBook(bookRequestDTO);
		ApiResponse<BookResponseDTO> response = ApiResponse.<BookResponseDTO>builder()
				.status("SUCCESS")
				.message("New Book Added Successfully")
				.data(bookResponseDTO).build();
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("books/getbookbyid/{bookId}")
	public  ResponseEntity<ApiResponse<BookResponseDTO>> getBookById(@PathVariable int bookId) {
		BookResponseDTO bookResponseDTO = bookService.getBookById(bookId);
				ApiResponse<BookResponseDTO> response = ApiResponse.<BookResponseDTO>builder()
						.status("SUCCESS")
						.message("Book Details Retrieved Successfully")
						.data(bookResponseDTO).build();
		return ResponseEntity.status(HttpStatus.FOUND).body(response);
		
	}
	
	@GetMapping("books/getallbooks")
	public ResponseEntity<ApiResponse<List<BookResponseDTO>>> getAllBooks() {
		List<BookResponseDTO> books = bookService.getAllBooks();
		ApiResponse<List<BookResponseDTO>> response = ApiResponse.<List<BookResponseDTO>>builder()
				.status("SUCCESS").message("Books retrieved successfully").data(books).build();
		return ResponseEntity.ok(response);
		
	}
}
