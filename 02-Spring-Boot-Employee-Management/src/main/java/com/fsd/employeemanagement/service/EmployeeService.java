package com.fsd.employeemanagement.service;

import com.fsd.employeemanagement.dto.EmployeeRequest;
import com.fsd.employeemanagement.dto.EmployeeResponse;
import com.fsd.employeemanagement.exception.DuplicateResourceException;
import com.fsd.employeemanagement.exception.ResourceNotFoundException;
import com.fsd.employeemanagement.model.Employee;
import com.fsd.employeemanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<EmployeeResponse> getAll(String department) {
        List<Employee> list = (department == null || department.isBlank())
                ? repository.findAll()
                : repository.findByDepartmentIgnoreCase(department);
        return list.stream().map(this::toResponse).toList();
    }

    public EmployeeResponse getById(Long id) {
        return toResponse(find(id));
    }

    public EmployeeResponse create(EmployeeRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email already registered: " + request.email());
        }
        Employee e = new Employee();
        apply(e, request);
        return toResponse(repository.save(e));
    }

    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee e = find(id);
        if (!e.getEmail().equalsIgnoreCase(request.email()) && repository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email already registered: " + request.email());
        }
        apply(e, request);
        return toResponse(repository.save(e));
    }

    public void delete(Long id) {
        repository.delete(find(id));
    }

    private Employee find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
    }

    private void apply(Employee e, EmployeeRequest r) {
        e.setName(r.name());
        e.setEmail(r.email());
        e.setDepartment(r.department());
        e.setDesignation(r.designation());
        e.setSalary(r.salary());
        e.setJoiningDate(r.joiningDate());
    }

    private EmployeeResponse toResponse(Employee e) {
        return new EmployeeResponse(e.getId(), e.getName(), e.getEmail(), e.getDepartment(),
                e.getDesignation(), e.getSalary(), e.getJoiningDate());
    }
}
