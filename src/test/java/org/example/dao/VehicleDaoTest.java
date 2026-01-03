package org.example.dao;

import jakarta.validation.ConstraintViolationException;
import org.example.configuration.SessionFactoryUtil;
import org.example.entity.TransportCompany;
import org.example.entity.Vehicle;
import org.example.entity.VehicleType;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VehicleDaoTest {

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

    private Vehicle createVehicle(TransportCompany company) {
        Vehicle vehicle = Vehicle.builder()
                .registrationNumber("CB1234AB")
                .type(VehicleType.TRUCK)
                .company(company)
                .build();

        VehicleDao.createVehicle(vehicle);
        return vehicle;
    }

    // ---------- CRUD ----------

    @Test
    public void givenVehicle_whenSave_thenGetOk() {
        TransportCompany company = createCompany();

        Vehicle vehicle = createVehicle(company);

        Vehicle db = VehicleDao.getVehicle(vehicle.getId());
        assertNotNull(db);
        assertEquals("CB1234AB", db.getRegistrationNumber());
        assertEquals(VehicleType.TRUCK, db.getType());
    }

    @Test
    public void givenVehicle_whenUpdate_thenValuesAreUpdated() {
        TransportCompany company = createCompany();
        Vehicle vehicle = createVehicle(company);

        Vehicle updated = Vehicle.builder()
                .registrationNumber("CA9999TT")
                .type(VehicleType.BUSS)
                .company(company)
                .build();

        VehicleDao.updateVehicle(vehicle.getId(), updated);

        Vehicle db = VehicleDao.getVehicle(vehicle.getId());
        assertEquals("CA9999TT", db.getRegistrationNumber());
        assertEquals(VehicleType.BUSS, db.getType());
    }

    @Test
    public void givenVehicle_whenDelete_thenVehicleIsRemoved() {
        TransportCompany company = createCompany();
        Vehicle vehicle = createVehicle(company);

        VehicleDao.deleteVehicle(vehicle.getId());

        assertNull(VehicleDao.getVehicle(vehicle.getId()));
    }

    // ---------- VALIDATION ----------

    @Test
    public void whenInvalidVehicle_thenConstraintViolationEx() {
        Vehicle vehicle = Vehicle.builder().build();

        assertThrows(
                ConstraintViolationException.class,
                () -> VehicleDao.createVehicle(vehicle)
        );
    }

    // ---------- FILTERS ----------

    @Test
    public void givenVehicles_whenFilterByType_thenCorrectOnesReturned() {
        TransportCompany company = createCompany();

        createVehicle(company);

        VehicleDao.createVehicle(
                Vehicle.builder()
                        .registrationNumber("CB5678AA")
                        .type(VehicleType.BUSS)
                        .company(company)
                        .build()
        );

        List<Vehicle> trucks =
                VehicleDao.getVehiclesByType(VehicleType.TRUCK);

        assertEquals(1, trucks.size());
        assertEquals(VehicleType.TRUCK, trucks.getFirst().getType());
    }

    @Test
    public void givenVehicles_whenFilterByCompany_thenCorrectOnesReturned() {
        TransportCompany company1 = createCompany();
        TransportCompany company2 = TransportCompany.builder()
                .name("Second Company")
                .initialCapital(BigDecimal.valueOf(3000))
                .build();

        TransportCompanyDao.createTransportCompany(company2);

        createVehicle(company1);

        VehicleDao.createVehicle(
                Vehicle.builder()
                        .registrationNumber("PB1111BB")
                        .type(VehicleType.TRUCK)
                        .company(company2)
                        .build()
        );

        List<Vehicle> result =
                VehicleDao.getVehiclesByCompany(company1.getId());

        assertEquals(1, result.size());
        assertEquals(company1.getId(), result.getFirst().getCompany().getId());
    }
}