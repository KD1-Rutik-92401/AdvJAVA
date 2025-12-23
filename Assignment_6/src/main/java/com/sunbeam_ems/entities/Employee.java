package com.sunbeam_ems.entities;

import java.time.LocalDate;
import java.util.Arrays;

import jakarta.persistence.*;
@Entity 
@Table(name="employees")
public class Employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="Emp_id")
	private long empid;
	@Column(unique=true,name="Name",length=50)
	private String name;
	@Column(name="Salary")
	private int salary;
	@Enumerated(EnumType.STRING)
	@Column(name="EmpType")
	private Emptype emptype;
	@Column(name="DOB")
	private LocalDate birthdate;
	@Column(length=50,name="Department")
	private String department;
	@Lob
	private byte[] image;
	
	public Employee() {
		
	}

	public Employee( String name, int salary, Emptype emptype, LocalDate birthdate, String department
		) {
		super();
		
		this.name = name;
		this.salary = salary;
		this.emptype = emptype;
		this.birthdate = birthdate;
		this.department = department;
		
	}

	public long getEmpid() {
		return empid;
	}

	public void setEmpid(long empid) {
		this.empid = empid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public Emptype getEmptype() {
		return emptype;
	}

	public void setEmptype(Emptype emptype) {
		this.emptype = emptype;
	}

	public LocalDate getBirthdate() {
		return birthdate;
	}

	public void setBirthdate(LocalDate birthdate) {
		this.birthdate = birthdate;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}

	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", name=" + name + ", salary=" + salary + ", emptype=" + emptype
				+ ", birthdate=" + birthdate + ", department=" + department + ", image=" + Arrays.toString(image) + "]";
	}
	
	

}
