package com.pramodvaddiraju.product_catalogue_service.service;

import com.pramodvaddiraju.product_catalogue_service.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    public Product saveProduct(Product product);
    Page<Product> getAllProducts(Pageable pageable);
    public Product getProductById(int id);
    void deleteProductById(int id);


}
