package com.example.redis_librarymgnt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RedisLibrarymgntApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisLibrarymgntApplication.class, args);
	}

}
