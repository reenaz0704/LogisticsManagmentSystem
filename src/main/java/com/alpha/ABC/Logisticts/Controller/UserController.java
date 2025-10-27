package com.alpha.ABC.Logisticts.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.ABC.Logisticts.DTO.OrderDto;
import com.alpha.ABC.Logisticts.DTO.ResponseStructure;
import com.alpha.ABC.Logisticts.Entity.Order;
import com.alpha.ABC.Logisticts.Service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	OrderService orderService;
	@PostMapping("/placeuserorder")
	public ResponseEntity<ResponseStructure<Order>> placeuserorder(@Valid @RequestBody OrderDto orderDto) {
		return orderService.placeuserorder(orderDto);
	}
	@PostMapping("/cancelOrder/{orderid}")
	public ResponseEntity<ResponseStructure<Order>> cancelorder(@PathVariable int orderid) {
		return orderService.cancelorder(orderid);
	}
}
