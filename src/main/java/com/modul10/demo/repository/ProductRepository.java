package com.modul10.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository; 
import com.modul10.demo.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
