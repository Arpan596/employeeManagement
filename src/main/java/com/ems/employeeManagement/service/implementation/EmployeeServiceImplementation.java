package com.ems.employeeManagement.service.implementation;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ems.employeeManagement.dto.EmployeeRequest;
import com.ems.employeeManagement.dto.EmployeeResponse;
import com.ems.employeeManagement.entity.Employee;
import com.ems.employeeManagement.entity.EmployeeStatus;
import com.ems.employeeManagement.exception.DuplicateEmailException;
import com.ems.employeeManagement.exception.EmployeeNotFoundException;
import com.ems.employeeManagement.repository.EmployeeRepository;
import com.ems.employeeManagement.service.EmployeeService;

@Service
public class EmployeeServiceImplementation implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImplementation(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    @Transactional
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        if (employeeRepository.existsByEmailAddress(request.emailAddress())) {
            throw new DuplicateEmailException(request.emailAddress());
        }

        Employee employee = Employee.builder()
                .employeeName(request.employeeName())
                .emailAddress(request.emailAddress())
                .mobileNumber(request.mobileNumber())
                .department(request.department())
                .designation(request.designation())
                .salary(request.salary())
                .joiningDate(request.joiningDate())
                .employeeStatus(request.employeeStatus())
                .build();

        Employee savedEmployee = employeeRepository.save(employee);
        return mapToResponse(savedEmployee);
    }

    @Override
    public EmployeeResponse getEmployeeById(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException(employeeId));

        if (employee.isDeleted()) {
            throw new EmployeeNotFoundException(employeeId);
        }

        return mapToResponse(employee);
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findByDeletedFalse()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public Page<EmployeeResponse> getAllEmployees(Pageable pageable) {
        return employeeRepository.findByDeletedFalse(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public List<EmployeeResponse> searchEmployees(String name, String department) {
        List<Employee> employees;

        if (name != null && !name.isBlank() && department != null && !department.isBlank()) {
            employees = employeeRepository.findByEmployeeNameContainingIgnoreCaseOrDepartmentContainingIgnoreCase(
                    name,
                    department
            );
        } else if (name != null && !name.isBlank()) {
            employees = employeeRepository.findByEmployeeNameContainingIgnoreCase(name);
        } else if (department != null && !department.isBlank()) {
            employees = employeeRepository.findByDepartmentContainingIgnoreCase(department);
        } else {
            employees = employeeRepository.findByDeletedFalse();
        }

        return employees.stream()
                .filter(employee -> !employee.isDeleted())
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<EmployeeResponse> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartmentContainingIgnoreCase(department)
                .stream()
                .filter(employee -> !employee.isDeleted())
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<EmployeeResponse> getEmployeesByStatus(EmployeeStatus status) {
        return employeeRepository.findByDeletedFalseAndEmployeeStatus(status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public EmployeeResponse updateEmployee(Long employeeId, EmployeeRequest request) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException(employeeId));

        if (employee.isDeleted()) {
            throw new EmployeeNotFoundException(employeeId);
        }

        if (employeeRepository.existsByEmailAddressAndEmployeeIdNot(
                request.emailAddress(), employeeId
        )) {
            throw new DuplicateEmailException(request.emailAddress());
        }

        employee.setEmployeeName(request.employeeName());
        employee.setEmailAddress(request.emailAddress());
        employee.setMobileNumber(request.mobileNumber());
        employee.setDepartment(request.department());
        employee.setDesignation(request.designation());
        employee.setSalary(request.salary());
        employee.setJoiningDate(request.joiningDate());
        employee.setEmployeeStatus(request.employeeStatus());

        return mapToResponse(employeeRepository.save(employee));
    }

    @Override
    @Transactional
    public void deleteEmployee(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException(employeeId));

        if (employee.isDeleted()) {
            throw new EmployeeNotFoundException(employeeId);
        }

        employee.setDeleted(true);
        employee.setDeletedAt(LocalDateTime.now());
        employeeRepository.save(employee);
    }

    private EmployeeResponse mapToResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getEmployeeId(),
                employee.getEmployeeName(),
                employee.getEmailAddress(),
                employee.getMobileNumber(),
                employee.getDepartment(),
                employee.getDesignation(),
                employee.getSalary(),
                employee.getJoiningDate(),
                employee.getEmployeeStatus()
        );
    }
}
