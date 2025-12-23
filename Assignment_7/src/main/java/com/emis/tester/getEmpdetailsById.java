package com.emis.tester;

import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.emis.dao.Empdao;
import com.emis.dao.EmpdaoImpl;
import com.emis.utils.HibernateUtils;

public class getEmpdetailsById {
	public static void main(String[] args) {
		try(Scanner sc= new Scanner(System.in);
				SessionFactory sf= HibernateUtils.getSessionFactory()){
			Empdao empdao= new EmpdaoImpl();
			System.out.print("Enter the id: ");
			
			System.out.println(empdao.getEmpDetails(sc.nextLong()));
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
