package org.example.dao;

import jakarta.validation.*;
import org.example.configuration.SessionFactoryUtil;
import org.example.entity.Client;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Set;

    public class ClientDao {

        private static void validate(Client client) {
            try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
                Validator validator = factory.getValidator();
                Set<ConstraintViolation<Client>> violations = validator.validate(client);

                if (!violations.isEmpty()) {
                    throw new ConstraintViolationException(violations);
                }
            }
        }

        public static void createClient(Client client) {
            validate(client);
            Transaction tx = null;

            try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
                tx = session.beginTransaction();
                session.persist(client);
                tx.commit();
            } catch (Exception e) {
                if (tx != null) tx.rollback();
                throw e;
            }
        }

        public static Client getClient(long id) {
            try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
                return session.find(Client.class, id);
            }
        }

        public static List<Client> getClients() {
            try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
                return session.createQuery("SELECT c FROM Client c", Client.class)
                        .getResultList();
            }
        }

        public static void updateClient(long id, Client updated) {
            validate(updated);
            Transaction tx = null;

            try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
                tx = session.beginTransaction();
                Client dbClient = session.find(Client.class, id);
                dbClient.setName(updated.getName());
                dbClient.setHasPaid(updated.isHasPaid());
                tx.commit();
            } catch (Exception e) {
                if (tx != null) tx.rollback();
                throw e;
            }
        }

        public static void deleteClient(long id) {
            Transaction tx = null;

            try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
                tx = session.beginTransaction();
                Client client = session.find(Client.class, id);
                if (client != null) {
                    session.remove(client);
                }
                tx.commit();
            } catch (Exception e) {
                if (tx != null) tx.rollback();
                throw e;
            }
        }

        public static void markClientAsPaid(long id) {
            Transaction tx = null;

            try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
                tx = session.beginTransaction();
                Client client = session.find(Client.class, id);
                client.setHasPaid(true);
                tx.commit();
            } catch (Exception e) {
                if (tx != null) tx.rollback();
                throw e;
            }
        }
    }
