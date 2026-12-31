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

    @Override
    public void updateProduct(int id, ProductRequest request) {

        products.forEach(pro ->{
            if (pro.getId() == id){

                int index = products.indexOf(pro);

                Product product = pro;

                if (request.priceIn() != null){
                    product.setPriceIn(request.priceIn());
                }
                if (request.name() != null){
                    product.setName(request.name());
                }
                if(request.priceOut() != null){
                    product.setPriceOut(request.priceOut());
                }
                if(request.id() != null){
                    product.setId(request.id());
                }

                products.set(index, product);

            }
        });

    }

    @Override
    public void deleteProduct(int id) {
        products.removeIf(pro -> pro.getId() == id);

    }
}
