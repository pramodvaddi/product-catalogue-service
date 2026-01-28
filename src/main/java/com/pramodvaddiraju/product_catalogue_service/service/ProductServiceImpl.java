package com.pramodvaddiraju.product_catalogue_service.service;

import com.pramodvaddiraju.product_catalogue_service.entity.Product;
import com.pramodvaddiraju.product_catalogue_service.exception.ResourceNotFoundException;
import com.pramodvaddiraju.product_catalogue_service.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService{

    private ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Override
    public Product getProductById(int id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Not found with given id: " + id));
    }

    @Override
    public void deleteProductById(int id) {
        productRepository.deleteById(id);
    }
}
