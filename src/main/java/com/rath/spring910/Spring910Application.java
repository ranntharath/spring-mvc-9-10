package com.rath.spring910;


import com.rath.spring910.bean.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication // auto create constructor with final
@RequiredArgsConstructor
public class Spring910Application implements CommandLineRunner {

    // define dependencies
    private final ProductService productService;


    public static void main(String[] args) {

        SpringApplication.run(Spring910Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        productService.getAllProducts().forEach(System.out::println);

    }
}
