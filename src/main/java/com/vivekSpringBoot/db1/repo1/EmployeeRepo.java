package com.vivekSpringBoot.db1.repo1;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vivekSpringBoot.db1.model1.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

	
}
