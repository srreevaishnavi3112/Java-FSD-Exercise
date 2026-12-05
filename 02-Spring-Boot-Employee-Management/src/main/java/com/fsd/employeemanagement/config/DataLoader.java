package com.fsd.employeemanagement.config;

import com.fsd.employeemanagement.model.Employee;
import com.fsd.employeemanagement.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadEmployees(EmployeeRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(emp("Asha", "testemp@example.com", "IT", "Developer", "55000", LocalDate.of(2024, 6, 1)));
                repo.save(emp("Ravi", "ravi@example.com", "HR", "HR Executive", "42000", LocalDate.of(2023, 3, 15)));
                repo.save(emp("Meena", "meena@example.com", "IT", "Tester", "48000", LocalDate.of(2024, 1, 10)));
            }
        };
    }

    private Employee emp(String name, String email, String dept, String designation, String salary, LocalDate joined) {
        Employee e = new Employee();
        e.setName(name);
        e.setEmail(email);
        e.setDepartment(dept);
        e.setDesignation(designation);
        e.setSalary(new BigDecimal(salary));
        e.setJoiningDate(joined);
        return e;
    }
}