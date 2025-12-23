package com.emis.dao;

import java.time.LocalDate;
import java.util.List;

import com.emis.dtos.EmployeeDTO;
import com.sunbeam_ems.entities.Employee;

public interface Empdao {
	
	String addEmpDetails(Employee emp);
	Employee getEmpDetails(Long empid);
	List<EmployeeDTO> getEmployeeByDateDept(LocalDate date, String department);
	 String changeEmployeeSalary(Long empid, int increment);

}
