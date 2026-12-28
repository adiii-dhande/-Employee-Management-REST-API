package com.aditya.employeemanagement.repository;

import com.aditya.employeemanagement.model.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {
    Employee save(Employee employee);
    List<Employee> findAll();
    Optional<Employee> findById(long id);
    boolean update(long id, Employee employee);
    boolean deleteById(long id);
}
