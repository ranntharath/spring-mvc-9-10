package com.rath.spring910.controller;

import com.rath.spring910.dto.ProductRequest;
import com.rath.spring910.dto.ProductResponse;
import com.rath.spring910.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    // get all products
    @GetMapping
    public List<ProductResponse> getAllProducts(){
        return productService.getProducts();
    }

    // get product by id
//    /product/1
//    /product/5
    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable int id){
        return productService.getOneProduct(id);
    }

    // create product
    // request body
    @PostMapping
    public ProductResponse createProduct(@RequestBody ProductRequest request){
        return productService.createProduct(request);
    }

    @PutMapping("/{id}")
    public void updateProduct(@PathVariable int id, @RequestBody ProductRequest request ){
        productService.updateProduct(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id){
        productService.deleteProduct(id);
    }

}
