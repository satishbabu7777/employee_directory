
package com.example.employee.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class EmployeeRequest {

    @NotBlank(message = "Name must not be blank")
    private String name;

    @NotBlank(message = "Email must not be blank")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Department must not be blank")
    private String department;

    @Positive(message = "Salary must be greater than 0")
    private double salary;

    @NotNull(message = "Joining date is required")
    @PastOrPresent(message = "Joining date cannot be a future date")
    private LocalDate joiningDate;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public LocalDate getJoiningDate() { return joiningDate; }
    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }
}
