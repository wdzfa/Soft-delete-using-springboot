package com.wadzifa.soft_delete.service;

import org.hibernate.Filter;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wadzifa.soft_delete.entity.Books;
import com.wadzifa.soft_delete.repo.BookRepository;

import jakarta.persistence.EntityManager;

@Service
public class BookService {
    
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private EntityManager entityManager;

    public Books create(Books books){
        return bookRepository.save(books);
    }

    public void remove (Long id){
        bookRepository.deleteById(id);
    }

    // custome filter when show all data
    public Iterable<Books> findAll(boolean isDeleted){
        //return bookRepository.findAll();
        Session session = entityManager.unwrap(Session.class);
        Filter filter = session.enableFilter("deletedBookFilter");
        filter.setParameter("isDeleted", isDeleted);
        Iterable<Books> books = bookRepository.findAll();
        session.disableFilter("deletedBookFilter");
        return books;
    }
}
