package com.emis.dtos;

public class EmployeeDTO {
	private Long empid;
	private String name;
	private int salary;
	public EmployeeDTO(Long empid, String name, int salary) {
		super();
		this.empid = empid;
		this.name = name;
		this.salary = salary;
	}
	public Long getEmpid() {
		return empid;
	}
	public String getName() {
		return name;
	}
	public int getSalary() {
		return salary;
	}
	@Override
	public String toString() {
		return "EmployeeDTO [empid=" + empid + ", name=" + name + ", salary=" + salary + "]";
	}
	
	

}
