package com.msedcl.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.msedcl.main.entity.Books;

@Repository
public interface BookRepository extends JpaRepository<Books, Integer> {

}
