package com.fsd.employeemanagement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeResponse(Long id, String name, String email, String department, String designation,
                               BigDecimal salary, LocalDate joiningDate) {
}
