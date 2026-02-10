package com.dhana.training.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhana.training.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

}
