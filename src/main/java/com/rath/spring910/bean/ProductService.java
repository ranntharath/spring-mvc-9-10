package com.rath.spring910.bean;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class ProductService {

    @Bean
    public List<Product> getAllProducts(){

        List<Product> products = new ArrayList<>();

        Product product1 = new Product();
        product1.setId(1);
        product1.setName("coca");
        product1.setPrice(2000);

        products.add(product1);


        Product product2 = new Product();
        product2.setId(2);
        product2.setName("sting");
        product2.setPrice(3000);
        products.add(product2);

        return products;

    }


}
