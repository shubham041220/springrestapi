package com.shubham.BookApi.controller;

import com.shubham.BookApi.entity.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/books")
public class BookController {

    private Map<Long, Book> bookDb=new HashMap<>();
    private long c=1;

    @GetMapping
    public ResponseEntity<ArrayList<Book>> getAllBooks(){
        return ResponseEntity.ok(new ArrayList<>(bookDb.values()));
    }

    @PostMapping
    public  ResponseEntity<Book> createBook(@RequestBody Book book){
        bookDb.put(book.getId(),book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @GetMapping("/{id}")

    public  ResponseEntity<Book> getBookById(@PathVariable Long id){
        Book book=bookDb.get(id);
        return ResponseEntity.ok(book);

    }
    //put:update book fully
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateBook(@PathVariable Long id,@RequestBody  Book book){
        Book existing=bookDb.get(id);
        if(book==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        bookDb.put(id,book);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }
//
    @PatchMapping("/{id}/price")
    public ResponseEntity<Book> updateBook(@PathVariable Long id,@RequestBody  double price){
        Book existing=bookDb.get(id);
        if(existing==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        existing.setPrice(price);
        bookDb.put(id,existing);

        return ResponseEntity.ok(existing);

    }

}
