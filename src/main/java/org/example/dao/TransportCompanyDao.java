package org.example.dao;


import org.example.configuration.SessionFactoryUtil;
import org.example.dto.CompanyIncomeDto;
import org.example.dto.EmployeeDto;
import org.example.entity.Employee;
import org.example.entity.TransportCompany;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class TransportCompanyDao {

    // ================= CRUD =================

    public static void createTransportCompany(TransportCompany company) {
        Transaction tx = null;
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(company);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public static TransportCompany getTransportCompany(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.find(TransportCompany.class, id);
        }
    }

    public static List<TransportCompany> getTransportCompanies() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT c FROM TransportCompany c",
                    TransportCompany.class
            ).getResultList();
        }
    }

    public static void updateTransportCompany(long id, TransportCompany updated) {
        Transaction tx = null;
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            TransportCompany dbCompany = session.find(TransportCompany.class, id);
            if (dbCompany != null) {
                dbCompany.setName(updated.getName());
                dbCompany.setInitialCapital(updated.getInitialCapital());
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public static void deleteTransportCompany(long id) {
        Transaction tx = null;
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            TransportCompany company = session.find(TransportCompany.class, id);
            if (company != null) {
                session.remove(company);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // ================= СОРТИРАНЕ (т.7) =================

    public static List<TransportCompany> getCompaniesOrderByName() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT c FROM TransportCompany c ORDER BY c.name",
                    TransportCompany.class
            ).getResultList();
        }
    }

    public static List<CompanyIncomeDto> getCompaniesOrderByIncomeDesc() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT new org.example.dto.CompanyIncomeDto(" +
                            "c.id, c.name, SUM(t.price)) " +
                            "FROM Transport t JOIN t.company c " +
                            "GROUP BY c.id, c.name " +
                            "ORDER BY SUM(t.price) DESC",
                    CompanyIncomeDto.class
            ).getResultList();
        }
    }

    // ================= МИНИМАЛЕН БИЗНЕС СЦЕНАРИЙ =================
    // (оставяме ЕДИН, защото нямаш Service layer)

    public static void addEmployeeToCompany(long companyId, Employee employee) {
        Transaction tx = null;
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            TransportCompany company = session.find(TransportCompany.class, companyId);
            if (company != null) {
                employee.setCompany(company);
                session.persist(employee);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

}
