package com.example.demo_customer;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/customrs")
public class CustomerController {

	@GetMapping("/data")
	public String getCustomer() {
		return "Data From Demo Customer!!";
	}
}
