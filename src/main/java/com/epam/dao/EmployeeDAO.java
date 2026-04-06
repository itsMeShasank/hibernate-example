package com.epam.dao;

import com.epam.entity.Employee;
import com.epam.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EmployeeDAO {

    public void save(Employee emp) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(emp);

        tx.commit();
        session.close();
    }

    public Employee getById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employee emp = session.get(Employee.class, id);
        session.close();
        return emp;
    }
    public List<Employee> findByName(String name) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "FROM Employee e WHERE e.name = :name";

        List<Employee> result = session.createQuery(hql, Employee.class)
                .setParameter("name", name)
                .getResultList();

        session.close();
        return result;
    }
    public Employee findOneByName(String name) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "FROM Employee e WHERE e.name = :name";

        Employee emp = session.createQuery(hql, Employee.class)
                .setParameter("name", name)
                .uniqueResult();

        session.close();
        return emp;
    }

    public List<Employee> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employee> list = session.createQuery("FROM Employee", Employee.class).list();
        session.close();
        return list;
    }

    public void update(Long id, double newSalary) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee emp = session.get(Employee.class, id);
        if (emp != null) {
            emp.setSalary(newSalary);
        }

        tx.commit();
        session.close();
    }

    public void delete(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee emp = session.get(Employee.class, id);
        if (emp != null) {
            session.remove(emp);
        }

        tx.commit();
        session.close();
    }
}
