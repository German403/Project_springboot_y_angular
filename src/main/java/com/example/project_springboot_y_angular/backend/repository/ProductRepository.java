package com.example.project_springboot_y_angular.backend.repository;

import com.example.project_springboot_y_angular.backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    Product findByNombreIgnoreCase(String nombre);

}