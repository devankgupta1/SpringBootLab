package com.lombokdemo.service;

import org.springframework.stereotype.Service;

import com.lombokdemo.Employee; 



@Service
public class EmployeeService {

	private Employee employee=new Employee();

	public Employee getEmployee() {
		return employee;
	}

	public String checkStatus() 
	{
		if (employee.isActive()) 
		{
			return "Employee is ACTIVE";
		} 
		else 
		{
			return "Employee is INACTIVE";
		}
	}

	public String checkSalary(double amount) 
	{
		if (employee.getSalary() > amount) 
		{
			return "Salary is ABOVE " + amount;
		}
		else 
		{
			return "Salary is BELOW " + amount;
		}
	}
}
