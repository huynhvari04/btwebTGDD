package com.hutech.demo_HuynhThiVaRi.controller;

import com.hutech.demo_HuynhThiVaRi.model.Product;
import com.hutech.demo_HuynhThiVaRi.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // ===============================
    // HIỂN THỊ DANH SÁCH SẢN PHẨM
    // ===============================
    @GetMapping
    public String listProducts(Model model) {

        List<Product> list = productService.findAll();

        model.addAttribute("list", list);

        return "products/products-list";
    }

    // ===============================
    // FORM THÊM SẢN PHẨM
    // ===============================
    @GetMapping("/add")
    public String showAddForm(Model model) {

        model.addAttribute("product", new Product());

        return "products/add-product";
    }

    // ===============================
    // LƯU SẢN PHẨM
    // ===============================
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {

        productService.save(product);

        return "redirect:/products";
    }

    // ===============================
    // FORM UPDATE
    // ===============================
    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {

        Product product = productService.getProductById(id);

        model.addAttribute("product", product);

        return "products/update-product";
    }

    // ===============================
    // UPDATE PRODUCT
    // ===============================
    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable Long id,
                                @ModelAttribute Product product) {

        productService.updateProduct(id, product);

        return "redirect:/products";
    }

    // ===============================
    // DELETE PRODUCT
    // ===============================
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {

        productService.deleteProductById(id);

        return "redirect:/products";
    }

    // ===============================
    // PRODUCT DETAIL
    // ===============================
    @GetMapping("/detail/{id}")
    public String productDetail(@PathVariable Long id, Model model) {

        Product product = productService.getProductById(id);

        model.addAttribute("product", product);

        return "products/product-detail";
    }

    // ===============================
    // SEARCH PRODUCT
    // ===============================
    @GetMapping("/search")
    public String searchProducts(@RequestParam String keyword, Model model) {

        List<Product> list = productService.searchProducts(keyword);

        model.addAttribute("list", list);

        return "products/products-list";
    }
}