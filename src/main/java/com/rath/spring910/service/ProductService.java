package com.rath.spring910.service;

import com.rath.spring910.dto.ProductRequest;
import com.rath.spring910.dto.ProductResponse;

import java.util.List;

public interface ProductService {
    // get all product

    List<ProductResponse> getProducts();
    // get product by id
    ProductResponse getOneProduct(int id);

    //create product
    ProductResponse createProduct(ProductRequest request);

    // update
    void updateProduct(int id, ProductRequest request);

    void deleteProduct(int id);
}
