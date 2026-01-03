package org.example.dao;


import jakarta.validation.*;
import org.example.configuration.SessionFactoryUtil;
import org.example.dto.CompanyIncomeDto;
import org.example.dto.DriverIncomeDto;
import org.example.dto.DriverTransportCountDto;
import org.example.dto.TotalIncomeDto;
import org.example.entity.Employee;
import org.example.entity.Transport;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class TransportDao {

    // ================= VALIDATION =================

    private static void validate(Transport transport) {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            Set<ConstraintViolation<Transport>> violations = validator.validate(transport);

            if (!violations.isEmpty()) {
                throw new ConstraintViolationException(violations);
            }
        }
    }

    // ================= CRUD =================

    public static void createTransport(Transport transport) {
        validate(transport);
        Transaction tx = null;

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(transport);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public static Transport getTransport(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.find(Transport.class, id);
        }
    }

    public static List<Transport> getTransports() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT t FROM Transport t", Transport.class)
                    .getResultList();
        }
    }

    public static void updateTransport(long id, Transport updated) {
        validate(updated);
        Transaction tx = null;

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Transport db = session.find(Transport.class, id);

            if (db != null) {
                db.setStartLocation(updated.getStartLocation());
                db.setEndLocation(updated.getEndLocation());
                db.setDepartureDate(updated.getDepartureDate());
                db.setArrivalDate(updated.getArrivalDate());
                db.setCargoDescription(updated.getCargoDescription());
                db.setCargoWeight(updated.getCargoWeight());
                db.setPrice(updated.getPrice());
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public static void deleteTransport(long id) {
        Transaction tx = null;

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Transport transport = session.find(Transport.class, id);

            if (transport != null) {
                session.remove(transport);
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // ================= ФИЛТРИ (т.7) =================

    public static List<Transport> getTransportsByDestination(String destination) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT t FROM Transport t WHERE t.endLocation = :destination",
                            Transport.class)
                    .setParameter("destination", destination)
                    .getResultList();
        }
    }

    public static List<Transport> getTransportsByDriver(Employee employee) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT t FROM Transport t WHERE t.employee = :employee",
                            Transport.class)
                    .setParameter("employee", employee)
                    .getResultList();
        }
    }

    // ================= СПРАВКИ (т.9) =================

    // Общ брой превози
    public static Long getTotalTransportCount() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT COUNT(t.id) FROM Transport t",
                    Long.class
            ).getSingleResult();
        }
    }

    // Общ приход
    public static TotalIncomeDto getTotalIncome() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            BigDecimal sum = session.createQuery(
                    "SELECT COALESCE(SUM(t.price), 0) FROM Transport t",
                    BigDecimal.class
            ).getSingleResult();

            return new TotalIncomeDto(sum);
        }
    }

    // Брой превози по шофьор
    public static List<DriverTransportCountDto> getTransportCountByDriver() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT new org.example.dto.DriverTransportCountDto(" +
                            "e.id, e.name, COUNT(t.id)) " +
                            "FROM Transport t JOIN t.employee e " +
                            "GROUP BY e.id, e.name",
                    DriverTransportCountDto.class
            ).getResultList();
        }
    }

    // Приход по шофьор
    public static List<DriverIncomeDto> getIncomeByDriver() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT new org.example.dto.DriverIncomeDto(" +
                            "e.id, e.name, SUM(t.price)) " +
                            "FROM Transport t JOIN t.employee e " +
                            "GROUP BY e.id, e.name",
                    DriverIncomeDto.class
            ).getResultList();
        }
    }

    // Приход по компания
    public static List<CompanyIncomeDto> getIncomeByCompany() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT new org.example.dto.CompanyIncomeDto(" +
                            "c.id, c.name, SUM(t.price)) " +
                            "FROM Transport t JOIN t.company c " +
                            "GROUP BY c.id, c.name",
                    CompanyIncomeDto.class
            ).getResultList();
        }
    }

    // Приход за период
    public static BigDecimal getIncomeForPeriod(LocalDate from, LocalDate to) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT COALESCE(SUM(t.price), 0) FROM Transport t " +
                                    "WHERE t.departureDate BETWEEN :from AND :to",
                            BigDecimal.class
                    )
                    .setParameter("from", from)
                    .setParameter("to", to)
                    .getSingleResult();
        }
    }

    public static List<Transport> getTransportsWithVehicle() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT t FROM Transport t " +
                            "JOIN FETCH t.vehicle",
                    Transport.class
            ).getResultList();
        }
    }

}