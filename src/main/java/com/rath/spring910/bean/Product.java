package com.rath.spring910.bean;

import lombok.*;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@Component
public class Product {

    private int id;
    private String name;
    private float price;


}


