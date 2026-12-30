package com.rath.spring910.service.impl;

import com.rath.spring910.dto.ProductRequest;
import com.rath.spring910.dto.ProductResponse;
import com.rath.spring910.model.Product;
import com.rath.spring910.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final List<Product> products = new ArrayList<>();

    public ProductServiceImpl(){
//        Product product1 = new Product(1,"Coca", 2000,3000);
        products.add(new Product(1,"Coca", 2000,3000));
        products.add(new Product(2,"sting",3000,4000));
    }


    @Override
    public List<ProductResponse> getProducts() {

        // map Product -> ProductResponse (model -> dto)

        return products.stream()
                .map(pro -> new ProductResponse(
                        pro.getId(),
                        pro.getName(),
                        pro.getPriceOut()
                )).toList();
    }

    @Override
    public ProductResponse getOneProduct(int id) {

        Product product = products.stream()
                .filter(pro -> pro.getId() == id)
                .findFirst()
                .orElse(null);

        // Product -> ProductReponse
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPriceOut()
        );
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {

        Product product = new Product();

        product.setId(request.id());
        product.setName(request.name());
        product.setPriceIn(request.priceIn());
        product.setPriceOut(request.priceIn());

        products.add(product);

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPriceOut()
        );
    }
}
