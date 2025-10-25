package com.vivekSpringBoot.db2.serviceimpl2;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vivekSpringBoot.db2.model2.Student;
import com.vivekSpringBoot.db2.repo2.StudentRepo;
import com.vivekSpringBoot.db2.service2.StudentService;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentRepo studentRepo;
	
	@Override
	public Student saveStudentData(Student student) {
		
		Student savedStudent = studentRepo.save(student);
		
		return savedStudent;
	}

	@Override
	public List<Student> viewAllStudent() {
		
		List<Student> studList = studentRepo.findAll();
		
		return studList;
	}

}
