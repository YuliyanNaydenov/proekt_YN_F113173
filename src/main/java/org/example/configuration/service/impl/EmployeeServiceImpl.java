//package org.example.configuration.service.impl;
//
//import org.example.configuration.service.EmployeeService;
//import org.example.dao.EmployeeDao;
//import org.example.entity.Employee;
//
//import java.util.List;
//
//public class EmployeeServiceImpl implements EmployeeService {
//    private final EmployeeDao employeeDao = new EmployeeDaoImpl();
//
//    @Override
//    public void create(Employee employee) {
//        employeeDao.save(employee);
//    }
//
//    @Override
//    public Employee getById(Long id) {
//        return employeeDao.getById(id);
//    }
//
//    @Override
//    public List<Employee> getAll() {
//        return employeeDao.getAll();
//    }
//
//    @Override
//    public void update(Employee employee) {
//        employeeDao.update(employee);
//    }
//
//    @Override
//    public void delete(Long id) {
//        employeeDao.delete(id);
//    }
//}
