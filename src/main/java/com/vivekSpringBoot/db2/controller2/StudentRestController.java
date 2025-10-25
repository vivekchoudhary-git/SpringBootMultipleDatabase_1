package com.vivekSpringBoot.db2.controller2;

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
import com.vivekSpringBoot.db2.model2.Student;
import com.vivekSpringBoot.db2.service2.StudentService;

@RestController
@RequestMapping("/student")
public class StudentRestController {

	@Autowired
	private StudentService studentService;
	
	@PostMapping("/saveStudent")
	public ResponseEntity<Object> saveStudentDetails(@RequestBody Student student) {
		
		Student savedStudent = studentService.saveStudentData(student);
		
        if(ObjectUtils.isEmpty(savedStudent)) {
			
			return new ResponseEntity<>("Failed student data is not saved in database",HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		return new ResponseEntity<>(savedStudent,HttpStatus.CREATED);
	}
		
	
	@GetMapping("/viewStudents")
	public ResponseEntity<Object> viewAllStudentsDetails() {
		
		List<Student> studList = studentService.viewAllStudent();
		
		if(CollectionUtils.isEmpty(studList)) {
			
			return new ResponseEntity<>("Failed unable to get Students details", HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		return new ResponseEntity<>(studList,HttpStatus.OK);
	}
	
}
