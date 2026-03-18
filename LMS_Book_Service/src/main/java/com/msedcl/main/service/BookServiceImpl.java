package com.msedcl.main.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.msedcl.main.dto.BookRequestDTO;
import com.msedcl.main.dto.BookResponseDTO;
import com.msedcl.main.entity.Books;
import com.msedcl.main.exceptions.BookNotFoundException;
import com.msedcl.main.mapper.BookMapper;
import com.msedcl.main.repository.BookRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Service
@Slf4j
public class BookServiceImpl implements BookService {

	private BookRepository bookRepository;
	
	@Override
	public BookResponseDTO addBook(BookRequestDTO bookRequestDto) {
		Books books = BookMapper.toEntity(bookRequestDto);
		Books newBook = bookRepository.save(books);		
		return BookMapper.toDTO(newBook);
	}

	@Override
	public BookResponseDTO getBookById(Integer id) {
		Books books = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found for bookId :: " + id));
		return BookMapper.toDTO(books);
	}

	@Override
	public List<BookResponseDTO> getAllBooks() {

		return bookRepository.findAll().stream().map(BookMapper :: toDTO).toList();
	}

}
