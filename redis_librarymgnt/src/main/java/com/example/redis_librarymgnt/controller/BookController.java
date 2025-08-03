package com.example.redis_librarymgnt.controller;

import com.example.redis_librarymgnt.dto.BookDTO;
import com.example.redis_librarymgnt.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/library")
public class BookController {
    private final BookService bookService;
    @PostMapping("/add")
    public BookDTO add(@RequestBody BookDTO bookDTO){
        return bookService.add(bookDTO);
    }
    @GetMapping("/get/{id}")
    public BookDTO get(@PathVariable String id){
        return bookService.get(id);
    }

    @PutMapping("/update/{id}")
    public BookDTO update(@PathVariable String id,@RequestBody BookDTO bookDTO){
        return bookService.update(id,bookDTO);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable String id){
        return bookService.delete(id);
    }

}
