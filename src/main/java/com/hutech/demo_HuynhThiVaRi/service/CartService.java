package com.hutech.demo_HuynhThiVaRi.service;

import com.hutech.demo_HuynhThiVaRi.model.CartItem;
import com.hutech.demo_HuynhThiVaRi.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CartService {

    private Map<Long, CartItem> cart = new HashMap<>();

    public void addProduct(Product product, int quantity){

        CartItem item = cart.get(product.getId());

        if(item == null){
            cart.put(product.getId(), new CartItem(product, quantity));
        }else{
            item.setQuantity(item.getQuantity() + quantity);
        }
    }

    public Collection<CartItem> getCartItems(){
        return cart.values();
    }

    public double getTotalPrice(){

        return cart.values()
                .stream()
                .mapToDouble(CartItem::getTotal)
                .sum();
    }

    public void removeProduct(Long id){
        cart.remove(id);
    }

    public void clearCart(){
        cart.clear();
    }
}