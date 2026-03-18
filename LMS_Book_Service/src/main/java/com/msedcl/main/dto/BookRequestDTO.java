package com.msedcl.main.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BookRequestDTO {

	@NotBlank(message = "Title cannot be blank")
	private String title;
	
	@NotBlank(message = "Author name cannot be blank")
	private String author;
	
	@NotBlank(message = "AvailabilityStatus cannot be blank")
	private String availabilityStatus;
	
	@NotBlank(message = "IssuableStatus cannot be blank")
	 private String issuableStatus;
}
