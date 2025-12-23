package com.emis.dao;

import com.sunbeam_ems.entities.Employee;
import static com.emis.utils.HibernateUtils.getSessionFactory;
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

}
