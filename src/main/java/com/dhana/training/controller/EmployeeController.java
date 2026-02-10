package com.dhana.training.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhana.training.dto.EmployeeDTO;
import com.dhana.training.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	private final EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		super();
		this.employeeService = employeeService;
	}

	@PostMapping("/addEmployee")
	public ResponseEntity<EmployeeDTO> addEmployee(@RequestBody EmployeeDTO employee){
		EmployeeDTO addEmployee= employeeService.addEmployee(employee);
		return ResponseEntity.status(HttpStatus.CREATED).body(addEmployee);
		
	}
	
	@GetMapping("/getEmployee/{id}")
	public ResponseEntity<EmployeeDTO> getEmployee(@PathVariable Integer id){
		EmployeeDTO getEmployee= employeeService.getEmployeeById(id);
		return ResponseEntity.status(HttpStatus.OK).body(getEmployee);
		
	}
	
	@PutMapping("/updateEmployee/{id}")
	public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable Integer id,@RequestBody EmployeeDTO employee){
		EmployeeDTO updateEmployee= employeeService.updateEmployee(id,employee);
		return ResponseEntity.ok(updateEmployee);
		
	}
	
	@DeleteMapping("/deleteEmployee/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable Integer id){
	    employeeService.deleteEmployeeById(id);
		return ResponseEntity.noContent().build();
		
	}

}
