package com.fsd.employeemanagement.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequest(
        @NotBlank(message = "Name is required") String name,
        @NotBlank(message = "Email is required") @Email(message = "Email must be valid") String email,
        @NotBlank(message = "Department is required") String department,
        @NotBlank(message = "Designation is required") String designation,
        @NotNull(message = "Salary is required") @Positive(message = "Salary must be positive") BigDecimal salary,
        @PastOrPresent(message = "Joining date cannot be in the future") LocalDate joiningDate) {
}
