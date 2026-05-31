package com.storelite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.storelite.entity.Orders;

public interface OrderRepository extends JpaRepository<Orders,Long>{

}
