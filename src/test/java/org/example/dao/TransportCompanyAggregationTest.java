//package org.example.dao;
//
//import org.example.configuration.SessionFactoryUtil;
//import org.example.dto.CompanyIncomeDto;
//import org.example.entity.Client;
//import org.example.entity.Transport;
//import org.example.entity.TransportCompany;
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.junit.jupiter.api.*;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//class TransportCompanyAggregationTest {
//
//    private static SessionFactory sessionFactory;
//
//    @BeforeAll
//    static void setup() {
//        sessionFactory = SessionFactoryUtil.getSessionFactory();
//    }
//
//    @BeforeEach
//    void cleanDb() {
//        try (Session session = sessionFactory.openSession()) {
//            session.beginTransaction();
//
//            session.createMutationQuery("DELETE FROM Transport").executeUpdate();
//            session.createMutationQuery("DELETE FROM TransportCompany").executeUpdate();
//
//            session.getTransaction().commit();
//        }
//    }
//
//    // ---------- HELPERS ----------
//
//    private org.example.entity.Client createClient() {
//        org.example.entity.Client client = org.example.entity.Client.builder()
//                .name("Test Client")
//                .hasPaid(false)
//                .build();
//
//        ClientDao.createClient(client);
//        return client;
//
//
//    }
//
//    private TransportCompany createCompany(String name) {
//        TransportCompany company = TransportCompany.builder()
//                .name(name)
//                .initialCapital(BigDecimal.ZERO)
//                .build();
//
//        TransportCompanyDao.createTransportCompany(company);
//        return company;
//    }
//
//    private void createTransport(
//            TransportCompany company,
//            Client client,
//            BigDecimal price)
//    {
//        Transport transport = Transport.builder()
//                .departureDate(LocalDate.now())
//                .arrivalDate(LocalDate.now().plusDays(1))
//                .price(price)
//                .company(company)
//                .client(client)
//                .build();
//
//        try (Session session = sessionFactory.openSession()) {
//            session.beginTransaction();
//            session.persist(transport);
//            session.getTransaction().commit();
//        }
//    }
//
//    private void addTransport(TransportCompany company, org.example.entity.Client client, BigDecimal price) {
//        try (Session session = sessionFactory.openSession()) {
//            session.beginTransaction();
//
//            session.createMutationQuery(
//                            "INSERT INTO Transport(departureDate, arrivalDate, price, company, client) " +
//                                    "VALUES (:dep, :arr, :price, :company, :client)")
//                    .setParameter("dep", java.time.LocalDate.now())
//                    .setParameter("arr", java.time.LocalDate.now().plusDays(1))
//                    .setParameter("price", price)
//                    .setParameter("company", company)
//                    .setParameter("client", client)
//                    .executeUpdate();
//
//            session.getTransaction().commit();
//        }
//    }
//
//
//    // ---------- AGGREGATION TEST ----------
//
//    @Test
//    public void givenCompaniesWithTransports_whenOrderByIncomeDesc_thenCorrectOrder() {
//        TransportCompany c1 = createCompany("Company A");
//        TransportCompany c2 = createCompany("Company B");
//        Client client = createClient();
//
//        createTransport(c1, client, BigDecimal.valueOf(1000));
//        createTransport(c2, client, BigDecimal.valueOf(3000));
//
//        List<CompanyIncomeDto> result =
//                TransportCompanyDao.getCompaniesOrderByIncomeDesc();
//
//        assertEquals(2, result.size());
//        assertEquals("Company B", result.getFirst().getCompanyName());
//    }
//
//}
