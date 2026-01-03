package org.example;

import org.example.configuration.SessionFactoryUtil;
import org.example.dao.*;
import org.example.dto.DriverIncomeDto;
import org.example.dto.DriverTransportCountDto;
import org.example.entity.*;
import org.example.report.Report;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 1. Company
//        TransportCompany company = new TransportCompany();
//        company.setName("Test Company");
//        company.setInitialCapital(BigDecimal.valueOf(100000));
//        TransportCompanyDao.createTransportCompany(company);
//
// 2. Vehicle
//        Vehicle vehicle = new Vehicle();
//        vehicle.setRegistrationNumber("CB1234AB");
//        vehicle.setType(VehicleType.TRUCK);
//        vehicle.setCompany(company);
//        VehicleDao.createVehicle(vehicle);
//
// 3. Employee
//        Employee employee = new Employee();
//        employee.setName("Ivan Ivanov");
//        employee.setQualification(Qualification.CARGO);
//        employee.setSalary(BigDecimal.valueOf(2500));
//        employee.setCompany(company);
//        EmployeeDao.createEmployee(employee);
//
// 4. Client
//        Client client = new Client();
//        client.setName("Client A");
//        client.setHasPaid(false);
//        ClientDao.createClient(client);
//
// 5. Transport
//        Transport transport = new Transport();
//        transport.setStartLocation("Sofia");
//        transport.setEndLocation("Plovdiv");
//        transport.setDepartureDate(LocalDate.now());
//        transport.setArrivalDate(LocalDate.now().plusDays(1));
//        transport.setCargoDescription("Steel");
//        transport.setCargoWeight(BigDecimal.valueOf(1200));
//        transport.setPrice(BigDecimal.valueOf(1500));
//
//        transport.setCompany(company);
//        transport.setVehicle(vehicle);
//        transport.setEmployee(employee);
//        transport.setClient(client);
//
     //   TransportDao.createTransport(transport);
//
//        TransportCompany c1 = new TransportCompany();
//        c1.setName("AlphaTrans");
//        c1.setInitialCapital(BigDecimal.valueOf(10000));
//
//        TransportCompanyDao.createTransportCompany(c1);
//
//        Employee e1 = new Employee();
//        e1.setName("Ivan Ivanov");
//        e1.setQualification(Qualification.DRIVER);
//        e1.setSalary(BigDecimal.valueOf(2000));
//
//        TransportCompanyDao.addEmployeeToCompany(c1.getId(), e1);
//
//        Client client = new Client();
//        client.setName("ACME Ltd");
//        client.setHasPaid(true);
//
//        ClientDao.createClient(client);
//
//        Vehicle vehicle = new Vehicle();
//        vehicle.setRegistrationNumber("CA1234AB");
//        vehicle.setType(VehicleType.TRUCK);
//        vehicle.setCompany(c1);
//
//        VehicleDao.createVehicle(vehicle);
//
//
//        Transport t1 = new Transport();
//        t1.setStartLocation("Sofia");
//        t1.setEndLocation("Plovdiv");
//        t1.setDepartureDate(LocalDate.now());
//        t1.setArrivalDate(LocalDate.now().plusDays(1));
//        t1.setCargoDescription("Electronics");
//        t1.setCargoWeight(BigDecimal.valueOf(1200.0));
//        t1.setPrice(BigDecimal.valueOf(500));
//
//        t1.setCompany(c1);
//        t1.setEmployee(e1);
//        t1.setClient(client);
//        t1.setVehicle(vehicle);
//
//        TransportDao.createTransport(t1);

//        TransportCompanyDao.getTransportCompanies();
//        TransportDao.getTransports();
//
//        TransportDao.getTransportsByDestination("Plovdiv");
//        TransportCompanyDao.getCompaniesOrderByName();
//
//        TransportDao.getTotalTransportCount();
//        TransportDao.getIncomeByDriver();
//        TransportDao.getIncomeByCompany();
//        TransportDao.getIncomeForPeriod(
//                LocalDate.now().minusDays(5),
//                LocalDate.now().plusDays(5)
//        );
//
//
//        List<DriverIncomeDto> incomes = TransportDao.getIncomeByDriver();
//
//        List<String> lines = incomes.stream()
//                .map(i -> String.format(
//                        "Driver: %s (ID: %d) | Income: %s",
//                        i.getDriverName(),
//                        i.getDriverId(),
//                        i.getIncome()
//                ))
//                .toList();
//
//        FileUtil.writeLines("driver_income.txt", lines);
//
//
//
//        List<String> report =
//                Report.OverallReport(
//                        LocalDate.now().minusDays(30),
//                        LocalDate.now()
//                );
//
//        FileUtil.writeLines("overall_report.txt", report);
//

//        System.out.println("===== START APPLICATION TEST =====");
//
//        // =========================
//        // 1. TRANSPORT COMPANY CRUD
//        // =========================
//        TransportCompany company = new TransportCompany();
//        company.setName("AlphaTrans");
//        company.setInitialCapital(BigDecimal.valueOf(10000));
//
//        TransportCompanyDao.createTransportCompany(company);
//        System.out.println("Created company: " + company.getName());
//
//        company.setName("AlphaTransgender");
//        TransportCompanyDao.updateTransportCompany(company.getId(), company);
//        System.out.println("Updated company name");
//
//        // =========================
//        // 2. CLIENT CRUD
//        // =========================
//        Client client = new Client();
//        client.setName("Vasko Golemiq");
//        client.setHasPaid(false);
//
//        ClientDao.createClient(client);
//        System.out.println("Created client: " + client.getName());
//
//        ClientDao.markClientAsPaid(client.getId());
//        System.out.println("Client marked as paid");
//
//        // =========================
//        // 3. VEHICLE CRUD
//        // =========================
//        Vehicle vehicle = new Vehicle();
//        vehicle.setRegistrationNumber("CA1234AB");
//        vehicle.setType(VehicleType.TRUCK);
//        vehicle.setCompany(company);
//
//        VehicleDao.createVehicle(vehicle);
//        System.out.println("Created vehicle");
//
//        vehicle.setType(VehicleType.BUSS);
//        VehicleDao.updateVehicle(vehicle.getId(), vehicle);
//        System.out.println("Updated vehicle");
//
//        // =========================
//        // 4. EMPLOYEE CRUD
//        // =========================
//        Employee driver = new Employee();
//        driver.setName("Ivan Ivanov");
//        driver.setQualification(Qualification.DRIVER);
//        driver.setSalary(BigDecimal.valueOf(2500));
//        driver.setCompany(company);
//
//        EmployeeDao.createEmployee(driver);
//        System.out.println("Created employee: " + driver.getName());
//
//        driver.setSalary(BigDecimal.valueOf(2700));
//        EmployeeDao.updateEmployee(driver.getId(), driver);
//        System.out.println("Updated employee salary");
//
//        // =========================
//        // 5. TRANSPORT CREATE
//        // =========================
//        Transport transport = new Transport();
//        transport.setStartLocation("Sofia");
//        transport.setEndLocation("Plovdiv");
//        transport.setDepartureDate(LocalDate.now());
//        transport.setArrivalDate(LocalDate.now().plusDays(1));
//        transport.setCargoDescription("Electronics");
//        transport.setCargoWeight(BigDecimal.valueOf(1200.0));
//        transport.setPrice(BigDecimal.valueOf(500));
//
//        transport.setCompany(company);
//        transport.setEmployee(driver);
//        transport.setClient(client);
//        transport.setVehicle(vehicle);
//
//        TransportDao.createTransport(transport);
//        System.out.println("Created transport");
//
//        // =========================
//        // 7. FILTERS & SORTING
//        // =========================
//        System.out.println("\n-- Companies ordered by name --");
//        TransportCompanyDao.getCompaniesOrderByName()
//                .forEach(c -> System.out.println(c.getName()));
//
//        System.out.println("\n-- Employees by qualification DRIVER --");
//        EmployeeDao.getEmployeesByQualification(Qualification.DRIVER)
//                .forEach(e -> System.out.println(e.getName()));
//
//        System.out.println("\n-- Employees with salary > 2000 --");
//        EmployeeDao.getEmployeesWithSalaryGreaterThan(BigDecimal.valueOf(2000))
//                .forEach(e -> System.out.println(e.getName()));
//
//        System.out.println("\n-- Transports by destination Plovdiv --");
//        TransportDao.getTransportsByDestination("Plovdiv")
//                .forEach(t -> System.out.println(t.getStartLocation() + " -> " + t.getEndLocation()));
//
//        // =========================
//        // 9. REPORTS
//        // =========================
//        System.out.println("\n===== REPORTS =====");
//
//        System.out.println("Total transports: " +
//                TransportDao.getTotalTransportCount());
//
//        System.out.println("Total income: " +
//                TransportDao.getTotalIncome().getTotalIncome());
//
//        System.out.println("\n-- Transport count per driver --");
//        List<DriverTransportCountDto> counts =
//                TransportDao.getTransportCountByDriver();
//        counts.forEach(c ->
//                System.out.println(c.getDriverName() + ": " + c.getTransportCount()));
//
//        System.out.println("\n-- Income per driver --");
//        List<DriverIncomeDto> incomes =
//                TransportDao.getIncomeByDriver();
//        incomes.forEach(i ->
//                System.out.println(i.getDriverName() + ": " + i.getIncome()));
//
//        System.out.println("\nIncome for last 7 days: " +
//                TransportDao.getIncomeForPeriod(
//                        LocalDate.now().minusDays(7),
//                        LocalDate.now()
//                ));
//
//        // =========================
//        // 8. FILE WRITE & READ
//        // =========================
//        List<String> reportLines = incomes.stream()
//                .map(i -> i.getDriverName() + " -> " + i.getIncome())
//                .toList();
//
//        FileUtil.writeLines("driver_income.txt", reportLines);
//
//        System.out.println("\n-- File content: driver_income.txt --");
//        FileUtil.readLines("driver_income.txt")
//                .forEach(System.out::println);
//
//        // =========================
//        // CLEANUP (optional)
//        // =========================
//        TransportDao.deleteTransport(transport.getId());
//        EmployeeDao.deleteEmployee(driver.getId());
//        VehicleDao.deleteVehicle(vehicle.getId());
//        ClientDao.deleteClient(client.getId());
//        TransportCompanyDao.deleteTransportCompany(company.getId());
//
        //System.out.println("\n===== END APPLICATION TEST =====");


//        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
//            session.beginTransaction();
//
//            session.createMutationQuery("DELETE FROM Transport").executeUpdate();
//            session.createMutationQuery("DELETE FROM Vehicle").executeUpdate();
//            session.createMutationQuery("DELETE FROM Employee").executeUpdate();
//            session.createMutationQuery("DELETE FROM Client").executeUpdate();
//            session.createMutationQuery("DELETE FROM TransportCompany").executeUpdate();
//
//            session.getTransaction().commit();
//        }

        System.out.println("===== START APPLICATION TEST =====");

                // =========================
                // 1. TRANSPORT COMPANY CRUD
                // =========================
                TransportCompany company = new TransportCompany();
                company.setName("AlphaTrans");
                company.setInitialCapital(BigDecimal.valueOf(10000));

                TransportCompanyDao.createTransportCompany(company);
                System.out.println("Created company: " + company.getName());

                company.setName("AlphaTrans Updated");
                TransportCompanyDao.updateTransportCompany(company.getId(), company);
                System.out.println("Updated company name");

                // =========================
                // 2. CLIENT CRUD + PAID
                // =========================
                Client client = new Client();
                client.setName("Vasko Golemiq");
                client.setHasPaid(false);

                ClientDao.createClient(client);
                System.out.println("Created client: " + client.getName());

                client.setName("Vasko Golemiq Updated");
                ClientDao.updateClient(client.getId(), client);
                System.out.println("Updated client name");

                ClientDao.markClientAsPaid(client.getId());
                System.out.println("Client marked as paid");

                // =========================
                // 3. VEHICLE CRUD
                // =========================
                Vehicle vehicle = new Vehicle();
                vehicle.setRegistrationNumber("CA1234AB");
                vehicle.setType(VehicleType.TRUCK);
                vehicle.setCompany(company);

                VehicleDao.createVehicle(vehicle);
                System.out.println("Created vehicle");

                vehicle.setType(VehicleType.BUSS);
                VehicleDao.updateVehicle(vehicle.getId(), vehicle);
                System.out.println("Updated vehicle type");

                // =========================
                // 4. EMPLOYEE CRUD
                // =========================
                Employee driver = new Employee();
                driver.setName("Ivan Ivanov");
                driver.setQualification(Qualification.DRIVER);
                driver.setSalary(BigDecimal.valueOf(2500));
                driver.setCompany(company);

                EmployeeDao.createEmployee(driver);
                System.out.println("Created employee: " + driver.getName());

                driver.setSalary(BigDecimal.valueOf(2700));
                EmployeeDao.updateEmployee(driver.getId(), driver);
                System.out.println("Updated employee salary");

                // =========================
                // 5. TRANSPORT CREATE
                // =========================
                Transport transport = new Transport();
                transport.setStartLocation("Sofia");
                transport.setEndLocation("Plovdiv");
                transport.setDepartureDate(LocalDate.now());
                transport.setArrivalDate(LocalDate.now().plusDays(1));
                transport.setCargoDescription("Electronics");
                transport.setCargoWeight(BigDecimal.valueOf(1200));
                transport.setPrice(BigDecimal.valueOf(500));
                transport.setCompany(company);
                transport.setEmployee(driver);
                transport.setClient(client);
                transport.setVehicle(vehicle);

                TransportDao.createTransport(transport);
                System.out.println("Created transport");

                // =========================
                // 7. FILTERS & SORTING
                // =========================
                System.out.println("\n-- Companies ordered by name --");
                TransportCompanyDao.getCompaniesOrderByName()
                        .forEach(c -> System.out.println(c.getName()));

                System.out.println("\n-- Companies ordered by income --");
                TransportCompanyDao.getCompaniesOrderByIncomeDesc()
                        .forEach(c ->
                                System.out.println(c.getCompanyName() + " -> " + c.getIncome())
                        );

                System.out.println("\n-- Employees by qualification DRIVER --");
                EmployeeDao.getEmployeesByQualification(Qualification.DRIVER)
                        .forEach(e -> System.out.println(e.getName()));

                System.out.println("\n-- Employees with salary > 2000 --");
                EmployeeDao.getEmployeesWithSalaryGreaterThan(BigDecimal.valueOf(2000))
                        .forEach(e -> System.out.println(e.getName()));

                System.out.println("\n-- Transports by destination Plovdiv --");
                TransportDao.getTransportsByDestination("Plovdiv")
                        .forEach(t ->
                                System.out.println(t.getStartLocation() + " -> " + t.getEndLocation())
                        );

                // =========================
                // 9. REPORTS
                // =========================
                System.out.println("\n===== REPORTS =====");

                System.out.println("Total transports: " +
                        TransportDao.getTotalTransportCount());

                System.out.println("Total income: " +
                        TransportDao.getTotalIncome().getTotalIncome());

                System.out.println("\n-- Transport count per driver --");
                TransportDao.getTransportCountByDriver()
                        .forEach(c ->
                                System.out.println(c.getDriverName() + ": " + c.getTransportCount())
                        );

                System.out.println("\n-- Income per driver --");
                List<DriverIncomeDto> incomes =
                        TransportDao.getIncomeByDriver();

                incomes.forEach(i ->
                        System.out.println(i.getDriverName() + ": " + i.getIncome())
                );

                System.out.println("\n-- Income per company --");
                TransportDao.getIncomeByCompany()
                        .forEach(c ->
                                System.out.println(c.getCompanyName() + ": " + c.getIncome())
                        );

                System.out.println("\nIncome for last 7 days: " +
                        TransportDao.getIncomeForPeriod(
                                LocalDate.now().minusDays(7),
                                LocalDate.now()
                        ));

                // =========================
                // 8. FILE WRITE & READ
                // =========================
        List<String> transportLines = TransportDao.getTransportsWithVehicle()
                .stream()
                        .map(t ->
                                t.getStartLocation() + " -> " +
                                        t.getEndLocation() + " | " +
                                        t.getDepartureDate() + " | " +
                                        t.getArrivalDate() + " | " +
                                        t.getPrice() + " | " +
                                        t.getVehicle().getRegistrationNumber()
                        )
                        .toList();

                FileUtil.writeLines("transports.txt", transportLines);

                System.out.println("\n-- File content: transports.txt --");
                FileUtil.readLines("transports.txt")
                        .forEach(System.out::println);

                // =========================
                // VALIDATION DEMO
                // =========================
                try {
                    Client invalidClient = new Client();
                    ClientDao.createClient(invalidClient);
                } catch (Exception e) {
                    System.out.println("\nValidation works: " +
                            e.getClass().getSimpleName());
                }

                // =========================
                // CLEANUP
                // =========================
                TransportDao.deleteTransport(transport.getId());
                EmployeeDao.deleteEmployee(driver.getId());
                VehicleDao.deleteVehicle(vehicle.getId());
                ClientDao.deleteClient(client.getId());
                TransportCompanyDao.deleteTransportCompany(company.getId());

                System.out.println("\n===== END APPLICATION TEST =====");

        Report.OverallReport(
                LocalDate.now().minusDays(30),
                LocalDate.now(),
                "OverallReport.txt"
        );


        FileUtil.readLines("OverallReport.txt")
                .forEach(System.out::println);



    }
        }
