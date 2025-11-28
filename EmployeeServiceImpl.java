package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.EmployeeDao;
import com.codegnan.dao.EmployeeDaoImpl;
import com.codegnan.model.Employee;

public class EmployeeServiceImpl implements EmployeeService {

	@Override
	public void addEmployee(Employee employee) {
		EmployeeDao dao =new EmployeeDaoImpl();
	}

	@Override
	public List<Employee> getAllEmployee() {
	
		return null;
	}

	@Override
	public Employee getEmployeeById(int id) throws EmployeeNotFoundException {

		// TODO Auto-generated method stub
		return dao.findById(id);
	}

	@Override
	public Employee updateEmployee(Employee employee) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		return dao.update(employee);
	}

	@Override
	public void deleteEmployee(int id) throws EmployeeNotFoundException {
		dao.deleteById(id);
		
		
	}

}
