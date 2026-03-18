package com.msedcl.main.mapper;

import com.msedcl.main.dto.BookRequestDTO;
import com.msedcl.main.dto.BookResponseDTO;
import com.msedcl.main.entity.Books;

public class BookMapper {
   
	public static Books toEntity(BookRequestDTO bookRequestDto) {
		Books books = new Books();
		books.setTitle(bookRequestDto.getTitle());
		books.setAuthor(bookRequestDto.getAuthor());
		books.setAvailabilityStatus(bookRequestDto.getAvailabilityStatus());
		books.setIssuableStatus(bookRequestDto.getIssuableStatus());
		return books;
	}
	
	public static BookResponseDTO toDTO(Books book) {
		return new BookResponseDTO(book.getTitle(),book.getAuthor(),book.getAvailabilityStatus(), book.getIssuableStatus());
	}
}
