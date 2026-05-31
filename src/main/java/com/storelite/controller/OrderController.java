package com.storelite.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.storelite.entity.Orders;
import com.storelite.service.OrderService;

@RestController

@RequestMapping("/orders")

@CrossOrigin("*")
public class OrderController {
	
	 @Autowired
	    OrderService service;

	    @PostMapping
	    public Orders saveOrder(
	            @RequestBody Orders order) {

	        return service.saveOrder(order);
	    }

	    @GetMapping
	    public List<Orders> getOrders() {

	        return service.getAllOrders();
	    }

}
