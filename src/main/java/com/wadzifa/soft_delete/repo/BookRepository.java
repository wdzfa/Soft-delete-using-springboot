package com.wadzifa.soft_delete.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wadzifa.soft_delete.entity.Books;

public interface BookRepository extends JpaRepository<Books,Long> {
    
}
