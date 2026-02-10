package com.example.springbootlearning.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//this is the entity class so we need to give entity annotation
@Entity
//to create table in mysql we are giving table ,if we didn't specify the table name the class name is table name(Student)
@Table(name="student")
public class Student {
	
	//to create a primary key (id) annotation
	@Id
	//while inserting data automatically id is created
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int rollNo;
	
	//to declare it is a column ,if we explicitly provide the name then the given name is considered else the field value is considered
	@Column(name="student_name")
	private String name;
	@Column(name="student_percentage")
	private float percentage;
	@Column(name="student_branch")
	private String branch;
	
	//we are generating getter and setter for this fields
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getPercentage() {
		return percentage;
	}
	public void setPercentage(float percentage) {
		this.percentage = percentage;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	
	//we are generating toString method for all the fields
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", percentage=" + percentage + ", branch=" + branch
				+ "]";
	}

	//create default and parameterized constructor ,id is not needed because it will be created automatically
	public Student() {
		
	}
	public Student(String name, float percentage, String branch) {
		super();
		this.name = name;
		this.percentage = percentage;
		this.branch = branch;
	}
	
}
