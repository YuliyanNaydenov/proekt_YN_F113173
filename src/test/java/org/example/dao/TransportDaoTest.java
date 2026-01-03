package org.example.dao;

import jakarta.validation.ConstraintViolationException;
import org.example.configuration.SessionFactoryUtil;
import org.example.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TransportDaoTest {

    private static SessionFactory sessionFactory;

    @BeforeAll
    static void setup() {
        sessionFactory = SessionFactoryUtil.getSessionFactory();
    }

    @BeforeEach
    void cleanDb() {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();

            session.createMutationQuery("DELETE FROM Transport").executeUpdate();
            session.createMutationQuery("DELETE FROM Vehicle").executeUpdate();
            session.createMutationQuery("DELETE FROM Employee").executeUpdate();
            session.createMutationQuery("DELETE FROM Client").executeUpdate();
            session.createMutationQuery("DELETE FROM TransportCompany").executeUpdate();

            session.getTransaction().commit();
        }
    }


    // ---------- HELPERS ----------

    private TransportCompany createCompany() {
        TransportCompany company = TransportCompany.builder()
                .name("Test Company")
                .initialCapital(BigDecimal.valueOf(5000))
                .build();
        TransportCompanyDao.createTransportCompany(company);
        return company;
    }

    private Client createClient() {
        Client client = Client.builder()
                .name("Client")
                .hasPaid(true)
                .build();
        ClientDao.createClient(client);
        return client;
    }

    private Employee createEmployee(TransportCompany company) {
        Employee employee = Employee.builder()
                .name("Driver")
                .qualification(Qualification.DRIVER)
                .salary(BigDecimal.valueOf(2000))
                .company(company)
                .build();
        EmployeeDao.createEmployee(employee);
        return employee;
    }

    private Vehicle createVehicle(TransportCompany company) {
        Vehicle vehicle = Vehicle.builder()
                .registrationNumber("CB1234AB")
                .company(company)
                .type(VehicleType.BUSS)
                .build();

        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(vehicle);
            session.getTransaction().commit();
        }
        return vehicle;
    }
    private Transport createTransport(
            TransportCompany company,
            Client client,
            Employee employee,
            BigDecimal price,
            String destination,
            LocalDate departure
    ) {
        Vehicle vehicle = createVehicle(company);

        Transport transport = Transport.builder()
                .startLocation("Sofia")
                .endLocation(destination)
                .departureDate(departure)
                .arrivalDate(departure.plusDays(1))
                .cargoDescription("Cargo")
                .cargoWeight(BigDecimal.valueOf(100))
                .price(price)
                .vehicle(vehicle)
                .company(company)
                .client(client)
                .employee(employee)
                .build();

        TransportDao.createTransport(transport);
        return transport;
    }

    // ---------- CRUD ----------

    @Test
    public void givenTransport_whenSave_thenGetOk() {
        TransportCompany company = createCompany();
        Client client = createClient();
        Employee employee = createEmployee(company);

        Transport transport = createTransport(
                company, client, employee,
                BigDecimal.valueOf(1000),
                "Plovdiv",
                LocalDate.now()
        );

        Transport db = TransportDao.getTransport(transport.getId());
        assertNotNull(db);
        assertEquals("Plovdiv", db.getEndLocation());
    }

    @Test
    public void whenInvalidTransport_thenConstraintViolationEx() {
        Transport transport = Transport.builder().build();
        assertThrows(
                ConstraintViolationException.class,
                () -> TransportDao.createTransport(transport)
        );
    }

    // ---------- FILTERS ----------

    @Test
    public void givenTransports_whenFilterByDestination_thenCorrectOnesReturned() {
        TransportCompany company = createCompany();
        Client client = createClient();
        Employee employee = createEmployee(company);

        createTransport(company, client, employee,
                BigDecimal.valueOf(500), "Varna", LocalDate.now());

        createTransport(company, client, employee,
                BigDecimal.valueOf(800), "Burgas", LocalDate.now());

        List<Transport> result =
                TransportDao.getTransportsByDestination("Varna");

        assertEquals(1, result.size());
        assertEquals("Varna", result.getFirst().getEndLocation());
    }

    @Test
    public void givenTransports_whenFilterByDriver_thenCorrectOnesReturned() {
        TransportCompany company = createCompany();
        Client client = createClient();
        Employee employee = createEmployee(company);

        createTransport(company, client, employee,
                BigDecimal.valueOf(700), "Ruse", LocalDate.now());

        List<Transport> result =
                TransportDao.getTransportsByDriver(employee);

        assertEquals(1, result.size());
    }

    // ---------- BASIC AGGREGATION ----------

    @Test
    public void givenTransports_whenGetTotalTransportCount_thenCorrect() {
        TransportCompany company = createCompany();
        Client client = createClient();
        Employee employee = createEmployee(company);

        createTransport(company, client, employee,
                BigDecimal.valueOf(100), "X", LocalDate.now());

        createTransport(company, client, employee,
                BigDecimal.valueOf(200), "Y", LocalDate.now());

        Long count = TransportDao.getTotalTransportCount();
        assertEquals(2L, count);
    }

    @Test
    public void givenTransports_whenGetTotalIncome_thenCorrect() {
        TransportCompany company = createCompany();
        Client client = createClient();
        Employee employee = createEmployee(company);

        createTransport(company, client, employee,
                BigDecimal.valueOf(1000), "A", LocalDate.now());

        createTransport(company, client, employee,
                BigDecimal.valueOf(2000), "B", LocalDate.now());

        BigDecimal income =
                TransportDao.getTotalIncome().getTotalIncome();

        assertEquals(0,
                income.compareTo(BigDecimal.valueOf(3000)));
    }

    @Test
    public void givenTransports_whenGetIncomeForPeriod_thenCorrect() {
        TransportCompany company = createCompany();
        Client client = createClient();
        Employee employee = createEmployee(company);

        createTransport(company, client, employee,
                BigDecimal.valueOf(1000), "A",
                LocalDate.of(2024, 1, 10));

        createTransport(company, client, employee,
                BigDecimal.valueOf(2000), "B",
                LocalDate.of(2024, 2, 10));

        BigDecimal income =
                TransportDao.getIncomeForPeriod(
                        LocalDate.of(2024, 1, 1),
                        LocalDate.of(2024, 1, 31)
                );

        assertEquals(0,
                income.compareTo(BigDecimal.valueOf(1000)));
    }
}
