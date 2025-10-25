package com.vivekSpringBoot.db1.service1;

import java.util.List;

import com.vivekSpringBoot.db1.model1.Employee;

public interface EmployeeService {

	Employee saveEmployeeData(Employee employee);
	
	List<Employee> viewAllEmployee();
	
}
