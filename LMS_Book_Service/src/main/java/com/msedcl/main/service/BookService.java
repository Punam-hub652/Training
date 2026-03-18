package com.msedcl.main.service;

import java.util.List;

import com.msedcl.main.dto.BookRequestDTO;
import com.msedcl.main.dto.BookResponseDTO;


public interface BookService {
	
	BookResponseDTO addBook(BookRequestDTO bookRequestDto);
		
	BookResponseDTO getBookById(Integer id);
		
	List<BookResponseDTO> getAllBooks();
}
