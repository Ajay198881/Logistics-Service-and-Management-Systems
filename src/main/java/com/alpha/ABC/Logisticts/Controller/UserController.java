package com.alpha.ABC.Logisticts.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.ABC.Logisticts.DTO.OrderDTO;
import com.alpha.ABC.Logisticts.DTO.ResponseStructure;
import com.alpha.ABC.Logisticts.Entity.Order;
import com.alpha.ABC.Logisticts.Service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	OrderService orderservice;

	@PostMapping("/placeorder")
	public ResponseEntity<ResponseStructure<Order>> placeorder(@RequestBody @Valid OrderDTO orderdto) {
		
		return orderservice.plceorder(orderdto);
		
	}
	
	@PutMapping("/cancelorder/{orderid}")
	public ResponseEntity<ResponseStructure<Order>> CancelOrder(@PathVariable @Valid int orderid) {
		
		return orderservice.CancelOrder(orderid);
	}
}
