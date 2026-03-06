package com.hutech.demo_HuynhThiVaRi.repository;

import com.hutech.demo_HuynhThiVaRi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String name);

}