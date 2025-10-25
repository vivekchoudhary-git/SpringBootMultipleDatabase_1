package com.vivekSpringBoot.db1.serviceimpl1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vivekSpringBoot.db1.model1.Employee;
import com.vivekSpringBoot.db1.repo1.EmployeeRepo;
import com.vivekSpringBoot.db1.service1.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	private EmployeeRepo employeeRepo;
	
	@Override
	public Employee saveEmployeeData(Employee employee) {
	
		Employee savedEmployee = employeeRepo.save(employee);
		
		return savedEmployee;
	}

	@Override
	public List<Employee> viewAllEmployee() {
		
		List<Employee> employeeList = employeeRepo.findAll();
		
		return employeeList;
	}

}
