package com.se.yatspark;


import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication

public class YatSparkApplication {

	public static void main(String[] args) {
		SpringApplication.run(YatSparkApplication.class, args);
	}

}


