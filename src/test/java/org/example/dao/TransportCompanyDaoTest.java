package org.example.dao;

import org.example.configuration.SessionFactoryUtil;
import org.example.entity.Employee;
import org.example.entity.Qualification;
import org.example.entity.TransportCompany;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TransportCompanyDaoTest {

    private static SessionFactory sessionFactory;

    @BeforeAll
    static void setup() {
        sessionFactory = SessionFactoryUtil.getSessionFactory();
    }

    @AfterAll
    static void close() {
        sessionFactory.close();
    }

    @BeforeEach
    void initTests() {
        sessionFactory.getSchemaManager().truncateMappedObjects();
    }

    @AfterEach
    void endTests() {
        sessionFactory.getSchemaManager().truncateMappedObjects();
    }

    // ---------- HELPERS ----------

    private TransportCompany createCompany(String name, BigDecimal capital) {
        TransportCompany company = TransportCompany.builder()
                .name(name)
                .initialCapital(capital)
                .build();

        TransportCompanyDao.createTransportCompany(company);
        return company;
    }

    // ---------- CRUD ----------

    @Test
    public void givenCompany_whenSave_thenGetOk() {
        TransportCompany company =
                createCompany("Company A", BigDecimal.valueOf(5000));

        TransportCompany db =
                TransportCompanyDao.getTransportCompany(company.getId());

        assertNotNull(db);
        assertEquals("Company A", db.getName());
    }

    @Test
    public void givenCompany_whenUpdate_thenValuesAreUpdated() {
        TransportCompany company =
                createCompany("Old Name", BigDecimal.valueOf(3000));

        TransportCompany updated = TransportCompany.builder()
                .name("New Name")
                .initialCapital(BigDecimal.valueOf(8000))
                .build();

        TransportCompanyDao.updateTransportCompany(company.getId(), updated);

        TransportCompany db =
                TransportCompanyDao.getTransportCompany(company.getId());

        assertEquals("New Name", db.getName());
        assertEquals(0,
                db.getInitialCapital().compareTo(BigDecimal.valueOf(8000)));
    }

    @Test
    public void givenCompany_whenDelete_thenCompanyIsRemoved() {
        TransportCompany company =
                createCompany("To Delete", BigDecimal.valueOf(4000));

        TransportCompanyDao.deleteTransportCompany(company.getId());

        assertNull(
                TransportCompanyDao.getTransportCompany(company.getId())
        );
    }

    // ---------- SORTING ----------

    @Test
    public void givenCompanies_whenOrderByName_thenSortedCorrectly() {
        createCompany("Zeta", BigDecimal.valueOf(1000));
        createCompany("Alpha", BigDecimal.valueOf(2000));
        createCompany("Beta", BigDecimal.valueOf(3000));

        List<TransportCompany> companies =
                TransportCompanyDao.getCompaniesOrderByName();

        assertEquals("Alpha", companies.get(0).getName());
        assertEquals("Beta", companies.get(1).getName());
        assertEquals("Zeta", companies.get(2).getName());
    }

    // ---------- BUSINESS ----------

    @Test
    public void givenCompany_whenAddEmployee_thenEmployeeIsAssigned() {
        TransportCompany company =
                createCompany("Employer", BigDecimal.valueOf(6000));

        Employee employee = Employee.builder()
                .name("Ivan Ivanov")
                .qualification(Qualification.DRIVER)
                .salary(BigDecimal.valueOf(2000))
                .build();

        TransportCompanyDao.addEmployeeToCompany(
                company.getId(), employee);

        assertEquals(1,
                EmployeeDao.getEmployees().size());
        assertEquals(company.getId(),
                EmployeeDao.getEmployees().getFirst()
                        .getCompany().getId());
    }
}
