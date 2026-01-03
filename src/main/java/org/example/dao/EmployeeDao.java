package org.example.dao;

import jakarta.validation.*;
import org.example.configuration.SessionFactoryUtil;
import org.example.dto.EmployeeDto;
import org.example.entity.Employee;
import org.example.entity.Qualification;
import org.example.entity.TransportCompany;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;


public class EmployeeDao {

    private static void validate(Employee employee) {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            Set<ConstraintViolation<Employee>> violations = validator.validate(employee);
            if (!violations.isEmpty()) {
                throw new ConstraintViolationException(violations);
            }
        }
    }

    public static void createEmployee(Employee employee) {
        validate(employee);
        Transaction tx = null;

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(employee);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public static Employee getEmployee(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.find(Employee.class, id);
        }
    }

    public static List<Employee> getEmployees() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT e FROM Employee e", Employee.class)
                    .getResultList();
        }
    }

    public static void updateEmployee(long id, Employee updated) {
        validate(updated);
        Transaction tx = null;

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Employee db = session.find(Employee.class, id);
            if (db != null) {
                db.setName(updated.getName());
                db.setQualification(updated.getQualification());
                db.setSalary(updated.getSalary());
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public static void deleteEmployee(long id) {
        Transaction tx = null;

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Employee employee = session.find(Employee.class, id);
            if (employee != null) {
                session.remove(employee);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public static List<Employee> getEmployeesByQualification(Qualification qualification) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT e FROM Employee e WHERE e.qualification = :q",
                            Employee.class)
                    .setParameter("q", qualification)
                    .getResultList();
        }
    }

    public static List<Employee> getEmployeesWithSalaryGreaterThan(BigDecimal salary) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT e FROM Employee e WHERE e.salary > :salary",
                            Employee.class)
                    .setParameter("salary", salary)
                    .getResultList();
        }
    }

    public static List<EmployeeDto> getEmployeeDtos() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT new org.example.dto.EmployeeDto(e.id, e.name, e.qualification) FROM Employee e",
                    EmployeeDto.class
            ).getResultList();
        }
    }
}