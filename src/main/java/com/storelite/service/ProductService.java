package com.storelite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.storelite.entity.Product;
import com.storelite.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
    ProductRepository repo;

    // SAVE PRODUCT
    public Product saveProduct(
            Product product) {

        return repo.save(product);
    }

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {

        return repo.findAll();
    }

    // UPDATE PRODUCT
    public Product updateProduct(
            Long id,
            Product product) {

        Product existingProduct =

            repo.findById(id).orElse(null);

        if(existingProduct != null) {

            existingProduct.setTitle(
                product.getTitle()
            );

            existingProduct.setDescription(
                product.getDescription()
            );

            existingProduct.setPrice(
                product.getPrice()
            );

            existingProduct.setStock(
                product.getStock()
            );

            existingProduct.setImageUrl(
                product.getImageUrl()
            );

            existingProduct.setRating(
                product.getRating()
            );

            return repo.save(
                existingProduct
            );
        }

        return null;
    }

    // DELETE PRODUCT
    public String deleteProduct(
            Long id) {

        repo.deleteById(id);

        return "Product Deleted";
    }
}