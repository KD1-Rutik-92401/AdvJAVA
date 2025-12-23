package com.emis.tester;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.SessionFactory;
import com.sunbeam_ems.entities.Employee;
import com.sunbeam_ems.entities.Emptype;
import com.emis.dao.Empdao;
import com.emis.dao.EmpdaoImpl;
import com.emis.utils.HibernateUtils;
import com.sunbeam_ems.entities.Emptype;

public class AddEmpDetails {
	
	public static void main(String[] args) {
		try(Scanner sc= new Scanner(System.in);
				SessionFactory sf=HibernateUtils
						.getSessionFactory())
		{
			Empdao empdao = new EmpdaoImpl();
			System.out.println("Enter Employee Details - Name, Salary, EmployementType, BirthDate,  Department ");
			Employee emp= new Employee(sc.next(),sc.nextInt(),Emptype.valueOf(sc.next().toUpperCase()),LocalDate.parse(sc.next()),sc.next());
			System.out.println(empdao.addEmpDetails(emp));
		}
	
	
	catch(Exception e) {
		e.printStackTrace();
	}
}

}
