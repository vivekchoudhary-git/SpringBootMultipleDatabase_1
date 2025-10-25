package com.vivekSpringBoot.db1.controller1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vivekSpringBoot.db1.model1.Employee;
import com.vivekSpringBoot.db1.service1.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeRestController {

	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/saveEmployee")
	public ResponseEntity<Object> saveEmployeeDetails(@RequestBody Employee employee) {
		
		Employee savedEmployee = employeeService.saveEmployeeData(employee);
		
		if(ObjectUtils.isEmpty(savedEmployee)) {
			
			return new ResponseEntity<>("Failed employee data is not saved in database",HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		return new ResponseEntity<>(savedEmployee,HttpStatus.CREATED);
	}
	
	@GetMapping("/viewEmployees")
	public ResponseEntity<Object> viewAllEmployeesDetails() {
		
		List<Employee> empList = employeeService.viewAllEmployee();
		
		if(CollectionUtils.isEmpty(empList)) {
			
			return new ResponseEntity<>("Failed unable to get Employees details", HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		return new ResponseEntity<>(empList,HttpStatus.OK);
	}
	
}
