
package com.example.employee.controller;

import com.example.employee.dto.*;
import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // 1. CREATE EMPLOYEE
    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(
            @Valid @RequestBody EmployeeRequest request) {

        Employee employee = service.createEmployee(request);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new ApiResponse<>(
                "Employee created successfully",
                employee,
                201));
    }

    // 2. GET ALL EMPLOYEES
    @GetMapping
    public ResponseEntity<ApiResponse<List<Employee>>> getAll() {

        List<Employee> employees = service.getAllEmployees();

        return ResponseEntity.ok(
            new ApiResponse<>(
                "Employees fetched successfully",
                employees,
                200));
    }

    // 3. GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> getById(
            @PathVariable Long id) {

        Employee employee = service.getEmployeeById(id);

        return ResponseEntity.ok(
            new ApiResponse<>(
                "Employee fetched successfully",
                employee,
                200));
    }

    // 4. FULL UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest request) {

        Employee employee = service.updateEmployee(id, request);

        return ResponseEntity.ok(
            new ApiResponse<>(
                "Employee updated successfully",
                employee,
                200));
    }

    // 5. PARTIAL UPDATE
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> patch(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {

        Employee employee = service.patchEmployee(id, updates);

        return ResponseEntity.ok(
            new ApiResponse<>(
                "Employee partially updated successfully",
                employee,
                200));
    }

    // 6. DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Long id) {

        service.deleteEmployee(id);

        return ResponseEntity.ok(
            new ApiResponse<>(
                "Employee deleted successfully",
                null,
                200));
    }

    // 7. GET EMPLOYEES BY DEPARTMENT
    @GetMapping("/department/{dept}")
    public ResponseEntity<ApiResponse<List<Employee>>> byDepartment(
            @PathVariable String dept) {

        List<Employee> employees =
            service.getByDepartment(dept);

        return ResponseEntity.ok(
            new ApiResponse<>(
                "Employees fetched by department",
                employees,
                200));
    }

    // 8. GET EMPLOYEES BY SALARY
    @GetMapping("/salary/{amount}")
    public ResponseEntity<ApiResponse<List<Employee>>> bySalary(
            @PathVariable double amount) {

        List<Employee> employees =
            service.getBySalary(amount);

        return ResponseEntity.ok(
            new ApiResponse<>(
                "Employees fetched by salary",
                employees,
                200));
    }

    // 9. SEARCH EMPLOYEES BY NAME
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Employee>>> search(
            @RequestParam String name) {

        List<Employee> employees =
            service.searchByName(name);

        return ResponseEntity.ok(
            new ApiResponse<>(
                "Employees searched successfully",
                employees,
                200));
    }
}
