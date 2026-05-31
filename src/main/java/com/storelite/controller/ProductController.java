package com.storelite.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.storelite.entity.Product;
import com.storelite.service.ProductService;

@RestController
@RequestMapping("/products")
@CrossOrigin("*")
public class ProductController {
	
	 @Autowired
	    ProductService service;

	    @PostMapping
	    public Product addProduct(@RequestBody Product product) {
	        return service.saveProduct(product);
	    }

	    @GetMapping
	    public List<Product> getProducts() {
	        return service.getAllProducts();
	    }
	    @PutMapping("/{id}")
	    public Product updateProduct(
	            @PathVariable Long id,
	            @RequestBody Product product) {

	        return service.updateProduct(id, product);
	    }
	    @DeleteMapping("/{id}")
	    public String deleteProduct(@PathVariable Long id) {

	        return service.deleteProduct(id);
	    }

}
