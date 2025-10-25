package com.vivekSpringBoot.db2.repo2;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vivekSpringBoot.db2.model2.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

}
