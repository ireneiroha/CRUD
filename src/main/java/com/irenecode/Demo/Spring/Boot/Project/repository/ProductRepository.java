package com.irenecode.Demo.Spring.Boot.Project.repository;

import com.irenecode.Demo.Spring.Boot.Project.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
    Product findByName(String name);
}
