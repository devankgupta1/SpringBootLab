package com.nit.customer;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class CustomerRestController 
{

	@PostMapping("/save")
	public Customer saveCustomer(@RequestBody Customer c) {
	    System.out.println(c); 
	    return c;
	}

    @GetMapping("/getCustomer/{id}")
    public int getCustomer(@PathVariable int id) 
    {

        Customer c = new Customer(101, "Devank");
        return id;
    }
}
