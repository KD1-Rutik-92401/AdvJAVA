package com.emis.tester;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.emis.dao.Empdao;
import com.emis.dao.EmpdaoImpl;
import com.emis.dtos.EmployeeDTO;
import com.emis.utils.HibernateUtils;

public class GetEmployeesByDateDept {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in);
             SessionFactory sf = HibernateUtils.getSessionFactory()) {

            Empdao empDao = new EmpdaoImpl();

            System.out.print("Enter birth date (yyyy-mm-dd): ");
            LocalDate date = LocalDate.parse(sc.next());

            System.out.print("Enter department name: ");
            String dept = sc.next();

            List<EmployeeDTO> list =
                    empDao.getEmployeeByDateDept(date, dept);

            if (list.isEmpty()) {
                System.out.println("No employees found.");
            } else {
                list.forEach(System.out::println);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
