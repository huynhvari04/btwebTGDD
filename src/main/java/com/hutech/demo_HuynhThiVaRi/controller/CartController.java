package com.hutech.demo_HuynhThiVaRi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CartController {

    @GetMapping("/cart")
    public String cartPage(Model model) {

        // truyền fragment content cho layout
        model.addAttribute("content", "cart/cart");

        return "layout";
    }
}