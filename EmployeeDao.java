package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;

public interface EmployeeDao {
	
	public void save(Employee employee);//create or save employee
	
	public List<Employee> findAll();//show all employees
	//search the employee by id
	public Employee findById(int id) throws EmployeeNotFoundException;
	
	//update the employee through id 
	public Employee update(Employee employee)throws EmployeeNotFoundException;
	
	//delete the employee through id
	public void deleteById (int id) throws EmployeeNotFoundException;

}
