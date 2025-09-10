package com.wadzifa.soft_delete.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wadzifa.soft_delete.dto.ResponseData;
import com.wadzifa.soft_delete.entity.Books;
import com.wadzifa.soft_delete.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    protected BookService bookService;

    @PostMapping
    public ResponseEntity<?> insertBook (@RequestBody Books data){
        ResponseData response = new ResponseData<>();

        Books books = new Books();
        books.setTitle(data.getTitle());
        books.setPrice(data.getPrice());
        
        response.setStatus(true);
        response.getMessages().add("Successfully add data of book");
        response.setPayload(bookService.create(books));
        return ResponseEntity.ok(response);
    }
    

    @DeleteMapping("/{id}")
    public void delete (@PathVariable("id") Long id){
        bookService.remove(id);
    }

    @GetMapping
    public Iterable<Books> findAll(@RequestParam(value = "isDeleted", required = false, defaultValue = "false") boolean isDeleted){
        return bookService.findAll(isDeleted);
    }

}
