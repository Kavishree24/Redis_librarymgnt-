package com.example.redis_librarymgnt.service;

import com.example.redis_librarymgnt.dto.BookDTO;
import com.example.redis_librarymgnt.entities.BookEntities;
import com.example.redis_librarymgnt.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    @CacheEvict(value = {"library", "library_all"}, allEntries = true)
    public BookDTO add(BookDTO bookDTO){
        BookEntities bookEntities = BookEntities.builder()
                .bookname(bookDTO.getBookname())
                .authorname(bookDTO.getAuthorname())
                .publishedyear(bookDTO.getPublishedyear())
                .build();
        bookRepository.save(bookEntities);
        return BookDTO.builder()
                .bookname(bookEntities.getBookname())
                .authorname(bookEntities.getAuthorname())
                .publishedyear(bookEntities.getPublishedyear())
                .build();
    }
    @Cacheable(value = "library" , key = "#id")
    public BookDTO get(String id){
        BookEntities bookEntities = bookRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Book not found"));
        return BookDTO.builder()
                .bookname(bookEntities.getBookname())
                .authorname(bookEntities.getAuthorname())
                .publishedyear(bookEntities.getPublishedyear())
                .build();
    }
    @CacheEvict(value = {"library", "library_all"}, allEntries = true)
    public BookDTO update(String id, BookDTO bookDTO){
        BookEntities bookEntities = bookRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Book not found"));
        bookEntities.setBookname(bookDTO.getBookname());
        bookEntities.setAuthorname(bookDTO.getAuthorname());
        bookEntities.setPublishedyear(bookDTO.getPublishedyear());
        bookRepository.save(bookEntities);
        return BookDTO.builder()
                .bookname(bookEntities.getBookname())
                .authorname(bookEntities.getAuthorname())
                .publishedyear(bookEntities.getPublishedyear())
                .build();
    }
    @CacheEvict(value = {"library", "library_all"}, allEntries = true)
    public String delete(String id){
        BookEntities bookEntities = bookRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Book not found"));
        bookRepository.delete(bookEntities);
        return "deleted successfully";
    }

    @Cacheable(value = "library_all")
    public List<BookEntities> getAll(){
        return bookRepository.findAll();
    }
}
