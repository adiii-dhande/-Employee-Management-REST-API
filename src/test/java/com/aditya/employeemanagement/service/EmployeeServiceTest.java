package com.aditya.employeemanagement.service;

import com.aditya.employeemanagement.model.Employee;
import com.aditya.employeemanagement.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {
    @Mock EmployeeRepository repository;
    @InjectMocks EmployeeService service;

    @Test
    void createsValidEmployee() {
        Employee input = new Employee("Rahul", "rahul@example.com", "IT", 35000);
        when(repository.save(any(Employee.class))).thenAnswer(call -> {
            Employee saved = call.getArgument(0);
            saved.setId(1L);
            return saved;
        });

        Employee result = service.create(input);

        assertEquals(1L, result.getId());
        assertEquals("Rahul", result.getName());
        verify(repository).save(input);
    }

    @Test
    void rejectsBlankEmployeeName() {
        Employee input = new Employee(" ", "rahul@example.com", "IT", 35000);
        assertThrows(ResponseStatusException.class, () -> service.create(input));
        verifyNoInteractions(repository);
    }

    @Test
    void returnsEmployeeWhenIdExists() {
        Employee employee = new Employee(1L, "Rahul", "rahul@example.com", "IT", 35000);
        when(repository.findById(1L)).thenReturn(Optional.of(employee));

        assertEquals("Rahul", service.findById(1L).getName());
    }

    @Test
    void reportsNotFoundForUnknownId() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResponseStatusException.class, () -> service.findById(99L));
    }

    @Test
    void reportsNotFoundWhenDeleteTargetDoesNotExist() {
        when(repository.deleteById(99L)).thenReturn(false);
        assertThrows(ResponseStatusException.class, () -> service.delete(99L));
    }
}
