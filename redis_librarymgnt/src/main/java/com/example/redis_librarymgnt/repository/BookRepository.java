package com.example.redis_librarymgnt.repository;

import com.example.redis_librarymgnt.entities.BookEntities;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BookRepository extends MongoRepository<BookEntities,String>{

}
