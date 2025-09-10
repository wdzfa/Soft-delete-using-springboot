package com.wadzifa.soft_delete.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wadzifa.soft_delete.entity.Books;
import com.wadzifa.soft_delete.repo.BookRepository;

@Service
public class BookService {
    
    @Autowired
    private BookRepository bookRepository;

    public Books create(Books books){
        return bookRepository.save(books);
    }

    public void remove (Long id){
        bookRepository.deleteById(id);
    }

    public Iterable<Books> findAll(){
        return bookRepository.findAll();
    }
}
