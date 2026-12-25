package com.ems.employeeManagement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ems.employeeManagement.dto.EmployeeRequest;
import com.ems.employeeManagement.dto.EmployeeResponse;
import com.ems.employeeManagement.entity.Employee;
import com.ems.employeeManagement.entity.EmployeeStatus;
import com.ems.employeeManagement.exception.DuplicateEmailException;
import com.ems.employeeManagement.repository.EmployeeRepository;
import com.ems.employeeManagement.service.implementation.EmployeeServiceImplementation;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplementationTests {

    @Mock
    private EmployeeRepository employeeRepository;

    private EmployeeServiceImplementation employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeServiceImplementation(employeeRepository);
    }

    @Test
    void createEmployeeShouldSaveAndReturnResponse() {
        EmployeeRequest request = validRequest("john@example.com");
        Employee employee = Employee.builder()
                .employeeId(1L)
                .employeeName(request.employeeName())
                .emailAddress(request.emailAddress())
                .mobileNumber(request.mobileNumber())
                .department(request.department())
                .designation(request.designation())
                .salary(request.salary())
                .joiningDate(request.joiningDate())
                .employeeStatus(request.employeeStatus())
                .build();

        when(employeeRepository.existsByEmailAddress("john@example.com")).thenReturn(false);
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        EmployeeResponse response = employeeService.createEmployee(request);

        assertEquals(1L, response.employeeId());
        assertEquals("john@example.com", response.emailAddress());
        verify(employeeRepository).save(any(Employee.class));
    }

    @Test
    void createEmployeeShouldRejectDuplicateEmail() {
        EmployeeRequest request = validRequest("duplicate@example.com");
        when(employeeRepository.existsByEmailAddress("duplicate@example.com")).thenReturn(true);

        assertThrows(DuplicateEmailException.class,
                () -> employeeService.createEmployee(request));
    }

    @Test
    void deleteEmployeeShouldPerformSoftDelete() {
        Employee employee = Employee.builder()
                .employeeId(5L)
                .employeeName("John")
                .deleted(false)
                .build();

        when(employeeRepository.findById(5L)).thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(5L);

        assertTrue(employee.isDeleted());
        assertNotNull(employee.getDeletedAt());
        verify(employeeRepository).save(employee);
    }

    private EmployeeRequest validRequest(String email) {
        return new EmployeeRequest(
                "John Doe",
                email,
                "9876543210",
                "IT",
                "Developer",
                new BigDecimal("50000.00"),
                LocalDate.of(2026, 1, 10),
                EmployeeStatus.ACTIVE
        );
    }
}
