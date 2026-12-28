package com.aditya.employeemanagement.service;

import com.aditya.employeemanagement.model.Employee;
import com.aditya.employeemanagement.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee create(Employee employee) {
        validate(employee);
        employee.setId(null);
        return repository.save(employee);
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }

    public Employee findById(long id) {
        checkId(id);
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found: " + id));
    }

    public Employee update(long id, Employee employee) {
        checkId(id);
        validate(employee);
        if (repository.findById(id).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found: " + id);
        }
        repository.update(id, employee);
        return repository.findById(id).orElseThrow();
    }

    public void delete(long id) {
        checkId(id);
        if (!repository.deleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found: " + id);
        }
    }

    private void checkId(long id) {
        if (id <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID must be positive");
    }

    private void validate(Employee employee) {
        if (employee == null || blank(employee.getName()) || blank(employee.getEmail())
                || blank(employee.getDepartment())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Name, email and department are required");
        }
        if (!employee.getEmail().contains("@")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Enter a valid email address");
        }
        if (employee.getSalary() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Salary cannot be negative");
        }
        employee.setName(employee.getName().trim());
        employee.setEmail(employee.getEmail().trim());
        employee.setDepartment(employee.getDepartment().trim());
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
