package com.storelite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.storelite.entity.Product;

public interface ProductRepository  extends JpaRepository<Product,Long>{

}
