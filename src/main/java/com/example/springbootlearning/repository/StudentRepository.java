package com.example.springbootlearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springbootlearning.entity.Student;

//to fetch data from jpa so we are extending JpaRepository ,first parameter is a class name(Student),second parameter(primary key datatype)
//JpaRepository has many default crud methods 
public interface StudentRepository  extends JpaRepository<Student, Integer>{
	
	

}
