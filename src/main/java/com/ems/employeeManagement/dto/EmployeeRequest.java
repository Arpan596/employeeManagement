package com.ems.employeeManagement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.ems.employeeManagement.entity.EmployeeStatus;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record EmployeeRequest(
        @NotBlank(message = "Employee name is required")
        String employeeName,

        @NotBlank(message = "Email address is required")
        @Email(message = "Email address must be valid")
        String emailAddress,

        @NotBlank(message = "Mobile number is required")
        @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must contain 10 digits")
        String mobileNumber,

        @NotBlank(message = "Department is required")
        String department,

        @NotBlank(message = "Designation is required")
        String designation,

        @NotNull(message = "Salary is required")
        @Positive(message = "Salary must be greater than 0")
        BigDecimal salary,

        @NotNull(message = "Joining date is required")
        LocalDate joiningDate,

        @NotNull(message = "Employee status is required")
        EmployeeStatus employeeStatus
) {
}
