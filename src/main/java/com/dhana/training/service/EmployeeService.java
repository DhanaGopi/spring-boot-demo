package com.dhana.training.service;

import org.springframework.stereotype.Service;

import com.dhana.training.dto.EmployeeDTO;
import com.dhana.training.entity.Employee;
import com.dhana.training.exception.EmployeeNotFoundException;
import com.dhana.training.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	public EmployeeDTO addEmployee(EmployeeDTO employee) {

	   Employee addemployee=employeeRepository.save(mapDTOToEntity(employee));
		
		return mapEntityToDTO(addemployee);
	}

	public EmployeeDTO getEmployeeById(Integer id) {
		Employee employee=employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFoundException("Employee not found with id " +id));
		return mapEntityToDTO(employee);
	}

	public EmployeeDTO updateEmployee(Integer id,EmployeeDTO employee) {
		Employee existingemployee=employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFoundException("Employee not found with id " +id));
		existingemployee.setEmpName(employee.getEmpName());
		existingemployee.setEmpMail(employee.getEmpMail());
		existingemployee.setEmpSalary(employee.getEmpSalary());
		Employee updatedemployee=employeeRepository.save(existingemployee);
		return mapEntityToDTO(updatedemployee);
	}

	public void deleteEmployeeById(Integer id) {
		if(!employeeRepository.existsById(id)) {
			throw new EmployeeNotFoundException("Employee not found with id " +id);
		}
		employeeRepository.deleteById(id);
		
	}
	
	private Employee mapDTOToEntity(EmployeeDTO dto) {
		Employee employee=new Employee();
		employee.setEmpName(dto.getEmpName());
		employee.setEmpMail(dto.getEmpMail());
		employee.setEmpSalary(dto.getEmpSalary());
		return employee;
	}
	
	private EmployeeDTO mapEntityToDTO(Employee employee) {
		EmployeeDTO dto=new EmployeeDTO(employee.getEmpId(),employee.getEmpName(),employee.getEmpMail(),employee.getEmpSalary());
	    return dto;
	}
	
	

}
