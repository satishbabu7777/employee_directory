
package com.example.employee.service;

import com.example.employee.dto.EmployeeRequest;
import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.exception.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Employee createEmployee(EmployeeRequest request) {

        if (repository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException(
                "Email already exists: " + request.getEmail());
        }

        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());

        return repository.save(employee);
    }

    // GET ALL
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // GET BY ID
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Employee not found with ID: " + id));
    }

    // FULL UPDATE
    public Employee updateEmployee(
            Long id, EmployeeRequest request) {

        Employee employee = getEmployeeById(id);

        repository.findByEmail(request.getEmail())
            .filter(existing -> !existing.getId().equals(id))
            .ifPresent(existing -> {
                throw new DuplicateEmailException(
                    "Email already exists");
            });

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());

        return repository.save(employee);
    }

    // PARTIAL UPDATE
    @Transactional
    public Employee patchEmployee(
            Long id, Map<String, Object> updates) {

        Employee employee = getEmployeeById(id);

        if (updates.isEmpty()) {
            throw new IllegalArgumentException(
                "At least one field is required");
        }

        updates.forEach((key, value) -> {

            switch (key) {

                case "name" -> {
                    if (!(value instanceof String s)
                            || s.isBlank()) {
                        throw new IllegalArgumentException(
                            "Name must not be blank");
                    }
                    employee.setName((String) value);
                }

                case "email" -> {
                    if (!(value instanceof String s)
                            || !s.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                        throw new IllegalArgumentException(
                            "Invalid email");
                    }

                    repository.findByEmail((String) value)
                        .filter(e -> !e.getId().equals(id))
                        .ifPresent(e -> {
                            throw new DuplicateEmailException(
                                "Email already exists");
                        });

                    employee.setEmail((String) value);
                }

                case "department" -> {
                    if (!(value instanceof String s)
                            || s.isBlank()) {
                        throw new IllegalArgumentException(
                            "Department must not be blank");
                    }
                    employee.setDepartment((String) value);
                }

                case "salary" -> {
                    if (!(value instanceof Number n)
                            || n.doubleValue() <= 0) {
                        throw new IllegalArgumentException(
                            "Salary must be greater than 0");
                    }
                    employee.setSalary(
                        ((Number) value).doubleValue());
                }

                case "joiningDate" -> {
                    if (!(value instanceof String s)) {
                        throw new IllegalArgumentException(
                            "Invalid joining date");
                    }

                    java.time.LocalDate date =
                        java.time.LocalDate.parse(s);

                    if (date.isAfter(java.time.LocalDate.now())) {
                        throw new IllegalArgumentException(
                            "Joining date cannot be in future");
                    }

                    employee.setJoiningDate(date);
                }

                default -> throw new IllegalArgumentException(
                    "Invalid field: " + key);
            }
        });

        return repository.save(employee);
    }

    // DELETE
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        repository.delete(employee);
    }

    // CUSTOM QUERY: DEPARTMENT
    public List<Employee> getByDepartment(String dept) {
        return repository.findByDepartmentIgnoreCase(dept);
    }

    // CUSTOM QUERY: SALARY
    public List<Employee> getBySalary(double amount) {
        return repository.findBySalaryGreaterThan(amount);
    }

    // CUSTOM QUERY: NAME
    public List<Employee> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }
}
