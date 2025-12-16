package com.example.demo;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class customerService {
	@Autowired
	private  Custrepo repo;
	
	
	public customer save(customer c)
	{
		return repo.save(c);
	}
	
	public List<customer> getAllCustomer()
	{
		return repo.findAll();
	}
	
	
	public customer getById(long id)
	{
		return repo.findById((int)id).orElse(null);
	}
	
	public customer update(Long id, customer updated) {
        customer c = getById(id);
        c.setName(updated.getName());
        c.setEmail(updated.getEmail());
        c.setPhone(updated.getPhone());
        c.setIn_amount(updated.getIn_amount());
        c.setRiskProfile(updated.getRiskProfile());
        return repo.save(c);
    }
	public void delete(long id)
	{
		repo.deleteById((int) id);
	}
	
	public long customerCount()
	{
		return repo.count();
	}
	

}







