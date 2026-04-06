package com.epam;

import com.epam.dao.EmployeeDAO;
import com.epam.entity.Employee;

import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        dao.save(new Employee("Shasank", 50000));
        dao.save(new Employee("Ravi", 60000));

        List<Employee> list = dao.getAll();
        list.forEach(e -> System.out.println(e.getName() + " " + e.getSalary()));

        dao.update(1L, 70000);

        Employee emp = dao.getById(1L);
        System.out.println("Updated Salary: " + emp.getSalary());

        dao.delete(2L);

        System.out.println("After Delete:");
        dao.getAll().forEach(e -> System.out.println(e.getName()));
    }
}