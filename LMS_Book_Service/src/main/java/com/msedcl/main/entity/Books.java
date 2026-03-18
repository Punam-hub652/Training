package com.msedcl.main.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="lms_books_master")
public class Books {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer bookId;
	
	@Column(name="title", nullable = false)
   private String title;
	
	@Column(name="author", nullable = false)
   private String author;
	
	@Column(name="availability_status", nullable = false)
   private String availabilityStatus;
	
	@Column(name="issuable_status", nullable = false)
   private String issuableStatus;
   
   
   
}
