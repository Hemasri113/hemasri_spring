package com.hcl.hemasri.controller;

import com.hcl.hemasri.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    // POST Mapping - Add product
    @PostMapping
    public Product addProduct(@RequestBody Product product) {

        products.add(product);

        return product;
    }

    // GET Mapping - Display all products
    @GetMapping
    public List<Product> getAllProducts() {

        return products;
    }
}
