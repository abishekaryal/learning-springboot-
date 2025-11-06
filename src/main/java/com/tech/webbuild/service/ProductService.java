package com.tech.webbuild.service;

import com.tech.webbuild.entity.Product;
import com.tech.webbuild.repo.ProductRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    public ProductRepo productRepo;
    public Product saveProduct() {
        Product product = new Product();
        product.setDescription("electronic item");
        product.setName("Ac");
        product.setCategory("electronic");
        product.setPrice(10.0);
        product.setImage("image link");
        return productRepo.save(product);
    }

}
