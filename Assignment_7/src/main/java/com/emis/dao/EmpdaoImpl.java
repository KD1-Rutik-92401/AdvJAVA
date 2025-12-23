package com.emis.dao;

import com.emis.dtos.EmployeeDTO;
import com.emis.utils.HibernateUtils;
import com.sunbeam_ems.entities.Employee;
import static com.emis.utils.HibernateUtils.getSessionFactory;
import java.time.LocalDate;
import java.util.List;
import org.hibernate.*;

public class EmpdaoImpl implements Empdao {

	@Override
	public String addEmpDetails(Employee emp) {
		String msg="Addding user details failed!!!";
		
		Session session=getSessionFactory().getCurrentSession();
		
		Transaction tx=session.beginTransaction();
		try {
			session.persist(emp);
			tx.commit();
			msg="Added user details successfully with ID"+emp.getEmpid();
		}catch(RuntimeException e) {
			if(tx!=null)
			{
				tx.rollback();
			}
			throw e;
		}
     
		return msg;
	}
	
	
	
	
	public Employee getEmpDetails (Long empid) {
		Employee employee=null;
		
		Session session=getSessionFactory().getCurrentSession();
		
		Transaction tx=session.beginTransaction();
		try {
			employee=session.find(Employee.class, empid);
			
			tx.commit();
			
		}
		catch(RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return employee;
		
	}
	
	
	
	public List<EmployeeDTO> getEmployeeByDateDept(
	        LocalDate date, String departmentName) {

	    List<EmployeeDTO> list;

	    String jpql =
	        "SELECT new com.emis.dtos.EmployeeDTO(e.empid, e.name, e.salary) " +
	        "FROM Employee e " +
	        "WHERE e.birthdate < :date " +
	        "AND e.department = :dept";

	    Session session = getSessionFactory().getCurrentSession();

	   	    Transaction tx = session.beginTransaction();

	    try {
	        list = session
	                .createQuery(jpql, EmployeeDTO.class)
	                .setParameter("date", date)
	                .setParameter("dept", departmentName)
	                .getResultList();

	        tx.commit();
	    } catch (RuntimeException e) {
	        if (tx != null)
	            tx.rollback();
	        throw e;
	    }

	    return list;
	}
	
	
	

	public String changeEmployeeSalary(Long empid, int increment) {

	    Employee emp = null;
	    String message = "Salary updation failed....";

	    String jpql = "select e from Employee e where e.empid = :em";

	    // 1. Get Session
	    Session session = getSessionFactory().getCurrentSession();

	    // 2. Begin Transaction
	    Transaction tx = session.beginTransaction();

	    try {
	        emp = session.createQuery(jpql, Employee.class)
	                     .setParameter("em", empid)
	                     .getSingleResult();   // SELECT

	        // emp is PERSISTENT
	        emp.setSalary(emp.getSalary() + increment); // dirty state

	        tx.commit();   // UPDATE happens here (dirty checking)

	        message = "Salary updated successfully....";

	    } catch (RuntimeException e) {
	        if (tx != null)
	            tx.rollback();
	        throw e;
	    }

	    // emp is now DETACHED
	    emp.setSalary(0); // ❌ NO EFFECT ON DB

	    return message;
	}

	



}
