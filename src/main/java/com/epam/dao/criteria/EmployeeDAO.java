package com.epam.dao.criteria;

import com.epam.entity.Employee;
import com.epam.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import jakarta.persistence.criteria.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public void save(Employee emp) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(emp);

        tx.commit();
        session.close();
    }

    public List<Employee> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
        Root<Employee> root = cq.from(Employee.class);

        cq.select(root);

        List<Employee> result = session.createQuery(cq).getResultList();

        session.close();
        return result;
    }

    public Employee getById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
        Root<Employee> root = cq.from(Employee.class);

        cq.select(root)
          .where(cb.equal(root.get("id"), id));

        Employee emp = session.createQuery(cq).uniqueResult();

        session.close();
        return emp;
    }

    public List<Employee> search(String name, Double minSalary, Double maxSalary) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
        Root<Employee> root = cq.from(Employee.class);

        List<Predicate> predicates = new ArrayList<>();

        if (name != null && !name.isEmpty()) {
            predicates.add(cb.like(root.get("name"), "%" + name + "%"));
        }

        if (minSalary != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("salary"), minSalary));
        }

        if (maxSalary != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("salary"), maxSalary));
        }

        cq.select(root)
          .where(predicates.toArray(new Predicate[0]));

        List<Employee> result = session.createQuery(cq).getResultList();

        session.close();
        return result;
    }

    public void updateSalary(Long id, double newSalary) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaUpdate<Employee> update = cb.createCriteriaUpdate(Employee.class);
        Root<Employee> root = update.from(Employee.class);

        update.set("salary", newSalary)
              .where(cb.equal(root.get("id"), id));

        int rows = session.createQuery(update).executeUpdate();
        System.out.println("Rows Updated: " + rows);

        tx.commit();
        session.close();
    }

    public void deleteById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaDelete<Employee> delete = cb.createCriteriaDelete(Employee.class);
        Root<Employee> root = delete.from(Employee.class);

        delete.where(cb.equal(root.get("id"), id));

        int rows = session.createQuery(delete).executeUpdate();
        System.out.println("Rows Deleted: " + rows);

        tx.commit();
        session.close();
    }
}