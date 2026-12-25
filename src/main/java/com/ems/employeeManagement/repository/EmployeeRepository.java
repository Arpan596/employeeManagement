package com.ems.employeeManagement.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ems.employeeManagement.entity.Employee;
import com.ems.employeeManagement.entity.EmployeeStatus;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByEmployeeNameContainingIgnoreCase(String employeeName);

    List<Employee> findByDepartmentContainingIgnoreCase(String department);

    List<Employee> findByEmployeeNameContainingIgnoreCaseOrDepartmentContainingIgnoreCase(
            String employeeName,
            String department
    );

    List<Employee> findByEmployeeStatus(EmployeeStatus employeeStatus);

    boolean existsByEmailAddress(String emailAddress);

    boolean existsByEmailAddressAndEmployeeIdNot(String emailAddress, Long employeeId);

    List<Employee> findByDeletedFalse();

    List<Employee> findByDeletedFalseAndEmployeeNameContainingIgnoreCase(String employeeName);

    List<Employee> findByDeletedFalseAndDepartmentContainingIgnoreCase(String department);

    List<Employee> findByDeletedFalseAndEmployeeNameContainingIgnoreCaseOrDeletedFalseAndDepartmentContainingIgnoreCase(
            String employeeName,
            String department
    );

    List<Employee> findByDeletedFalseAndEmployeeStatus(EmployeeStatus employeeStatus);

    Page<Employee> findByDeletedFalse(Pageable pageable);
}
