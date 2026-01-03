package org.example.dao;

import jakarta.validation.*;
import org.example.configuration.SessionFactoryUtil;
import org.example.dto.EmployeeDto;
import org.example.entity.Employee;
import org.example.entity.Qualification;
import org.example.entity.TransportCompany;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeDaoTest {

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

    private TransportCompany createCompany() {
        TransportCompany company = TransportCompany.builder()
                .name("Test Company")
                .initialCapital(BigDecimal.ZERO)          // ако е задължително
                .build();

        TransportCompanyDao.createTransportCompany(company);
        return company;
    }


    // ---------- DAO TESTS ----------

    @Test
    public void givenEmployee_whenSave_thenGetOk() {
        TransportCompany company = createCompany();

        Employee employee = Employee.builder()
                .name("Ivan Ivanov")
                .qualification(Qualification.DRIVER)
                .salary(BigDecimal.valueOf(2000))
                .company(company)
                .build();

        EmployeeDao.createEmployee(employee);

        List<Employee> employees = EmployeeDao.getEmployees();
        assertEquals(1, employees.size());
        assertEquals("Ivan Ivanov", employees.getFirst().getName());
        assertEquals(Qualification.DRIVER, employees.getFirst().getQualification());
    }

    @Test
    public void givenEmployee_whenUpdate_thenValuesAreUpdated() {
        TransportCompany company = createCompany();

        Employee employee = Employee.builder()
                .name("Old Name")
                .qualification(Qualification.DRIVER)
                .salary(BigDecimal.valueOf(1500.00))
                .company(company)
                .build();

        EmployeeDao.createEmployee(employee);

        Employee updated = Employee.builder()
                .name("New Name")
                .qualification(Qualification.CARGO)
                .salary(BigDecimal.valueOf(2500))
                .company(company)
                .build();

        EmployeeDao.updateEmployee(employee.getId(), updated);

        Employee dbEmployee = EmployeeDao.getEmployee(employee.getId());
        assertEquals("New Name", dbEmployee.getName());
        assertEquals(Qualification.CARGO, dbEmployee.getQualification());
        assertEquals(
                0,
                dbEmployee.getSalary().compareTo(BigDecimal.valueOf(2500)))
    ;}

    @Test
    public void givenEmployee_whenDelete_thenEmployeeIsRemoved() {
        TransportCompany company = createCompany();

        Employee employee = Employee.builder()
                .name("To Be Deleted")
                .qualification(Qualification.DRIVER)
                .salary(BigDecimal.valueOf(1800))
                .company(company)
                .build();

        EmployeeDao.createEmployee(employee);
        EmployeeDao.deleteEmployee(employee.getId());

        assertNull(EmployeeDao.getEmployee(employee.getId()));
    }

    @Test
    public void givenEmployees_whenFilterByQualification_thenCorrectEmployeesReturned() {
        TransportCompany company = createCompany();

        EmployeeDao.createEmployee(Employee.builder()
                .name("Driver 1")
                .qualification(Qualification.DRIVER)
                .salary(BigDecimal.valueOf(1800))
                .company(company)
                .build());

        EmployeeDao.createEmployee(Employee.builder()
                .name("Manager 1")
                .qualification(Qualification.SPECIAL)
                .salary(BigDecimal.valueOf(3000))
                .company(company)
                .build());

        List<Employee> drivers =
                EmployeeDao.getEmployeesByQualification(Qualification.DRIVER);

        assertEquals(1, drivers.size());
        assertEquals("Driver 1", drivers.getFirst().getName());
    }

    @Test
    public void givenEmployees_whenSalaryGreaterThan_thenCorrectEmployeesReturned() {
        TransportCompany company = createCompany();

        EmployeeDao.createEmployee(Employee.builder()
                .name("Low Salary")
                .qualification(Qualification.DRIVER)
                .salary(BigDecimal.valueOf(1500))
                .company(company)
                .build());

        EmployeeDao.createEmployee(Employee.builder()
                .name("High Salary")
                .qualification(Qualification.SPECIAL)
                .salary(BigDecimal.valueOf(3000))
                .company(company)
                .build());

        List<Employee> result =
                EmployeeDao.getEmployeesWithSalaryGreaterThan(BigDecimal.valueOf(2000));

        assertEquals(1, result.size());
        assertEquals("High Salary", result.getFirst().getName());
    }

    @Test
    public void givenEmployees_whenGetEmployeeDtos_thenDtosReturnedCorrectly() {
        TransportCompany company = createCompany();

        EmployeeDao.createEmployee(Employee.builder()
                .name("Ivan Ivanov")
                .qualification(Qualification.DRIVER)
                .salary(BigDecimal.valueOf(2000))
                .company(company)
                .build());

        List<EmployeeDto> dtos = EmployeeDao.getEmployeeDtos();

        assertEquals(1, dtos.size());
        assertEquals("Ivan Ivanov", dtos.getFirst().getName());
        assertEquals(Qualification.DRIVER, dtos.getFirst().getQualification());
    }

    // ---------- VALIDATION TEST ----------

    private List<String> validate(Employee employee) {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();

            return validator.validate(employee)
                    .stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.toList());
        }
    }

    @Test
    public void whenInvalidEmployee_thenAssertConstraintViolations() {

        TransportCompany company = createCompany();

        Employee employee = Employee.builder()

                .name("") // невалидно
                .qualification(Qualification.DRIVER)
                .salary(BigDecimal.valueOf(2000))
                .company(company)
                .build();

        List<String> messages = validate(employee);

        assertEquals(1, messages.size());
        assertEquals("Employee name cannot be blank!", messages.getFirst());
    }
}
