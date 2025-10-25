package com.vivekSpringBoot.db2.service2;

import java.util.List;

import com.vivekSpringBoot.db2.model2.Student;

public interface StudentService {

	Student saveStudentData(Student student);
	
	List<Student> viewAllStudent();
	
}
