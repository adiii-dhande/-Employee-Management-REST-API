package com.aditya.employeemanagement.repository;

import com.aditya.employeemanagement.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcEmployeeRepository implements EmployeeRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcEmployeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Employee save(Employee employee) {
        String sql = "INSERT INTO employees (name, email, department, salary) VALUES (?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, employee.getName());
            statement.setString(2, employee.getEmail());
            statement.setString(3, employee.getDepartment());
            statement.setDouble(4, employee.getSalary());
            return statement;
        }, keyHolder);

        Number id = keyHolder.getKey();
        if (id != null) employee.setId(id.longValue());
        return employee;
    }

    @Override
    public List<Employee> findAll() {
        String sql = "SELECT id, name, email, department, salary FROM employees ORDER BY id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Employee(
                rs.getLong("id"), rs.getString("name"), rs.getString("email"),
                rs.getString("department"), rs.getDouble("salary")));
    }

    @Override
    public Optional<Employee> findById(long id) {
        String sql = "SELECT id, name, email, department, salary FROM employees WHERE id = ?";
        List<Employee> result = jdbcTemplate.query(sql, (rs, rowNum) -> new Employee(
                rs.getLong("id"), rs.getString("name"), rs.getString("email"),
                rs.getString("department"), rs.getDouble("salary")), id);
        return result.stream().findFirst();
    }

    @Override
    public boolean update(long id, Employee employee) {
        String sql = "UPDATE employees SET name = ?, email = ?, department = ?, salary = ? WHERE id = ?";
        return jdbcTemplate.update(sql, employee.getName(), employee.getEmail(),
                employee.getDepartment(), employee.getSalary(), id) > 0;
    }

    @Override
    public boolean deleteById(long id) {
        return jdbcTemplate.update("DELETE FROM employees WHERE id = ?", id) > 0;
    }
}
