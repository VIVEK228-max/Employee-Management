package com.codegnan.dao;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;

public class EmployeeDaoImpl implements EmployeeDao{
	List<Employee> employeeList = new ArrayList<>();

	@Override
	public void save(Employee employee) {
	employeeList.add(employee);//to add Employee object to a list.
		
	}

	@Override
	public List<Employee> findAll() {
		return employeeList;
	}

	@Override
	public Employee findById(int id) throws EmployeeNotFoundException {
		for(Employee e: employeeList) {
			if(e.getId()==id) {
				return e;
			}
		}
		throw new EmployeeNotFoundException("Employee with Id :" + id + "Not Found");
		
	}

	@Override
	public Employee update(Employee employee) throws EmployeeNotFoundException {
		for(int i =0;i<employeeList.size();i++) {
			if(employeeList.get(i).getId()==employee.getId()) {
				employeeList.set(i, employee);
				return employee;
			}
		}
		throw new EmployeeNotFoundException("Employee with Id : " + employee.getId() + "Not found cannot update");
	}

	@Override
	public void deleteById(int id) throws EmployeeNotFoundException {
		boolean found = false;
		for(int i=0;i<employeeList.size();i++){
			if(employeeList.get(i).getId() == id) {
				employeeList.remove(i);
				found = true;
				break;
				
			}
		}
		if(!found) {
			throw new EmployeeNotFoundException("Employee with Id :" + id + "not Found cannot update");
			
		}
		
	}

	

}
