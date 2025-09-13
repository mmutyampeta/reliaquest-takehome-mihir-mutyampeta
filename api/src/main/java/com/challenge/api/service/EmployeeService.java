package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
public class EmployeeService {
    private final Map<UUID, Employee> employeeDirectory = new HashMap<>();

    public EmployeeService() {
        addMockEmployee("John", "Doe", "john.doe@company.com", "Engineer");
        addMockEmployee("Jane", "Smith", "jane.smith@company.com", "Manager");
        addMockEmployee("First", "Last", "first.last@company.com", "Intern");
    }

    private void addMockEmployee(String firstName, String lastName, String email, String jobTitle) {
        EmployeeImpl employee = new EmployeeImpl();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setFullName(firstName + " " + lastName);
        employee.setAge(25);
        employee.setSalary(100000);
        employee.setEmail(email);
        employee.setJobTitle(jobTitle);
        employee.setContractHireDate(Instant.now());

        employeeDirectory.put(employee.getUuid(), employee);
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeDirectory.values());
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        if (uuid == null) {
            throw new IllegalArgumentException("UUID cannot be null");
        }
        Employee employee = employeeDirectory.get(uuid);
        if (employee == null) {
            throw new NoSuchElementException("Employee not found for UUID: " + uuid);
        }
        return employee;
    }

    public Employee createEmployee(EmployeeImpl employee) {
        UUID uuid = UUID.randomUUID();
        employee.setUuid(uuid);
        employee.setFullName(newEmp.getFirstName() + " " + newEmp.getLastName());
        employee.setContractHireDate(Instant.now());
        employeeDirectory.put(uuid, employee);
        return employee;
    }
}
