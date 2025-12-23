package com.emis.tester;
import org.hibernate.SessionFactory;
import com.emis.utils.HibernateUtils;

public class TestHibernate {
	public static void main(String[] args) {
		try (SessionFactory sf=HibernateUtils
				.getSessionFactory())  //triggers class loading -> static init block
		{
			System.out.println("Hibernate up & running....");
		} //JVM - sf.close() -> DBCP is cleaned up & all db resources are closed.
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}





