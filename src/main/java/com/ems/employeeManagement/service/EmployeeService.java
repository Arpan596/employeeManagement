package com.ems.employeeManagement.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ems.employeeManagement.dto.EmployeeRequest;
import com.ems.employeeManagement.dto.EmployeeResponse;
import com.ems.employeeManagement.entity.EmployeeStatus;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeRequest request);

    EmployeeResponse getEmployeeById(Long employeeId);

    List<EmployeeResponse> getAllEmployees();

    Page<EmployeeResponse> getAllEmployees(Pageable pageable);

    List<EmployeeResponse> searchEmployees(String name, String department);

    List<EmployeeResponse> getEmployeesByDepartment(String department);

    List<EmployeeResponse> getEmployeesByStatus(EmployeeStatus status);

    EmployeeResponse updateEmployee(Long employeeId, EmployeeRequest request);

    void deleteEmployee(Long employeeId);
}
