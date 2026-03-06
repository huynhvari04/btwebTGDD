package com.hutech.demo_HuynhThiVaRi.service;

import com.hutech.demo_HuynhThiVaRi.model.Product;
import com.hutech.demo_HuynhThiVaRi.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product updateProduct(Long id, Product newProduct) {

        Product product = productRepository.findById(id).orElse(null);

        if (product != null) {
            product.setName(newProduct.getName());
            product.setPrice(newProduct.getPrice());
            product.setDescription(newProduct.getDescription());
            product.setIsPromotion(newProduct.getIsPromotion());
            product.setDiscountPercent(newProduct.getDiscountPercent());

            return productRepository.save(product);
        }

        return null;
    }

    public void deleteProductById(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }
}