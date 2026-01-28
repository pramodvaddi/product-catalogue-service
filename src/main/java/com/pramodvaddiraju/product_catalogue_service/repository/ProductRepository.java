package com.pramodvaddiraju.product_catalogue_service.repository;

import com.pramodvaddiraju.product_catalogue_service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {


}
