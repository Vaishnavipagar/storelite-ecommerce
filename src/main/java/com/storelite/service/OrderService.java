package com.storelite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.storelite.entity.Orders;
import com.storelite.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    OrderRepository repo;


    public Orders saveOrder(
            Orders order) {

        return repo.save(order);
    }

    public List<Orders> getAllOrders() {

        return repo.findAll();
    }

}
