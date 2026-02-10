package com.dhana.training.dto;

public class EmployeeDTO {
	
	
	private Integer empId;
	private String empName;
    private String empMail;
	private Float empSalary;

	public Integer getEmpId() {
		return empId;
	}
	public void setEmpId(Integer empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpMail() {
		return empMail;
	}
	public void setEmpMail(String empMail) {
		this.empMail = empMail;
	}
	
	public Float getEmpSalary() {
		return empSalary;
	}
	public void setEmpSalary(Float empSalary) {
		this.empSalary = empSalary;
	}
	
	public EmployeeDTO() {
		super();
	}
	public EmployeeDTO(Integer empId, String empName, String empMail, Float empSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empMail = empMail;
		this.empSalary = empSalary;
	}
	
	
	

}
