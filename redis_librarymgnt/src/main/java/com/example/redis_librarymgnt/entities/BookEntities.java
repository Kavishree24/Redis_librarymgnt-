package com.example.redis_librarymgnt.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serializable;


@Data
@Builder
@AllArgsConstructor
@Document(value = "library")
public class BookEntities implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;
    private String bookname;
    private String authorname;
    private int publishedyear;
}

