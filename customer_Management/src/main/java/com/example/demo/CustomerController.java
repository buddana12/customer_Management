package com.example.demo;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customer/")
public class CustomerController {
	@Autowired
	 private customerService service;
	
	@GetMapping("/")
	public List<customer> getAllcustomer()
	{
		return service.getAllCustomer();
	}
	@PostMapping
	public customer add(@RequestBody customer c)
	{
		return service.save(c);
	}
	
	 @PutMapping("/{id}")
	 public customer update(@PathVariable Long id,
			 				@RequestBody customer c)
	 {
		 return service.update(id, c);
	 }
	 
	 
	 @DeleteMapping("/{id}")
	 public void delete(@PathVariable Long id)
	 {
		 service.delete(id);
	 }
	 @GetMapping("/summary")
    public Map<String, Object> dashboardSummary() {
        Map<String, Object> map = new HashMap<>();
        map.put("totalCustomers", service.customerCount());
        return map;
    }
}

