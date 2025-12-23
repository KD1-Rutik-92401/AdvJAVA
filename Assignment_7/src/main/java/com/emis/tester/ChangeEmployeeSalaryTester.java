package com.emis.tester;

import java.util.Scanner;
import org.hibernate.SessionFactory;
import com.emis.dao.Empdao;
import com.emis.dao.EmpdaoImpl;
import com.emis.utils.HibernateUtils;

public class ChangeEmployeeSalaryTester {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in);
             SessionFactory sf = HibernateUtils.getSessionFactory()) {

            Empdao empDao = new EmpdaoImpl();

            System.out.print("Enter employee empid: ");
            Long empid = sc.nextLong();

            System.out.print("Enter salary increment: ");
            int increment = sc.nextInt();

            String result =
                    empDao.changeEmployeeSalary(empid, increment);

            System.out.println(result);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
