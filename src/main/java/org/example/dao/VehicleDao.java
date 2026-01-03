package org.example.dao;


import jakarta.validation.*;
import org.example.configuration.SessionFactoryUtil;
import org.example.entity.TransportCompany;
import org.example.entity.Vehicle;
import org.example.entity.VehicleType;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Set;

public class VehicleDao {

    private static void validate(Vehicle vehicle) {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            Set<ConstraintViolation<Vehicle>> violations = validator.validate(vehicle);
            if (!violations.isEmpty()) {
                throw new ConstraintViolationException(violations);
            }
        }
    }

    public static void createVehicle(Vehicle vehicle) {
        validate(vehicle);
        Transaction tx = null;

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(vehicle);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public static List<Vehicle> getVehicles() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT v FROM Vehicle v", Vehicle.class)
                    .getResultList();
        }
    }

    public static Vehicle getVehicle(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.find(Vehicle.class, id);
        }
    }

    public static void updateVehicle(long id, Vehicle updated) {
        validate(updated);
        Transaction tx = null;

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Vehicle db = session.find(Vehicle.class, id);
            if (db != null) {
                db.setRegistrationNumber(updated.getRegistrationNumber());
                db.setType(updated.getType());
                // company не се сменя тук, освен ако изрично не го искаш
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public static void deleteVehicle(long id) {
        Transaction tx = null;

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Vehicle vehicle = session.find(Vehicle.class, id);
            if (vehicle != null) {
                session.remove(vehicle);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // ===== СПРАВКИ =====

    public static List<Vehicle> getVehiclesByType(VehicleType type) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT v FROM Vehicle v WHERE v.type = :type",
                            Vehicle.class)
                    .setParameter("type", type)
                    .getResultList();
        }
    }

    public static List<Vehicle> getVehiclesByCompany(long companyId) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT v FROM Vehicle v WHERE v.company.id = :companyId",
                            Vehicle.class)
                    .setParameter("companyId", companyId)
                    .getResultList();
        }
    }
}