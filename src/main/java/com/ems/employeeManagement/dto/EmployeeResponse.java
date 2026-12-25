package com.ems.employeeManagement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.ems.employeeManagement.entity.EmployeeStatus;

public record EmployeeResponse(
        Long employeeId,
        String employeeName,
        String emailAddress,
        String mobileNumber,
        String department,
        String designation,
        BigDecimal salary,
        LocalDate joiningDate,
        EmployeeStatus employeeStatus
) {
}
