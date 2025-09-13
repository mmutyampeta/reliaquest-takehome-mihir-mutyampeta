package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import com.challenge.api.service.EmployeeService;
import com.challenge.api.DTO.EmployeeRequestBody;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;
/**
 * Fill in the missing aspects of this Spring Web REST Controller. Don't forget to add a Service layer.
 */
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {
    private final EmployeeService service;

    // constructor of controller object
    public EmployeeController(EmployeeService EmployeeService) {
        this.service = EmployeeService;
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee models as necessary.
     * @return One or more Employees.
     */
    @GetMapping
    // calling api/v1/employee executes this method
    public List<Employee> getAllEmployees() {
        service.getAllEmployees();
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee model as necessary.
     * @param uuid Employee UUID
     * @return Requested Employee if exists
     */
    @GetMapping("/{uuid}")
    public ResponseEntity<Employee> getEmployeeByUuid(UUID uuid) {
        employee = service.getEmployeeByUuid(uuid);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee of UUID: " + uuid + " was not found");
        }
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer.
     * @param requestBody hint!
     * @return Newly created Employee
     */
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody EmployeeRequestBody requestBody) {
        if (requestBody == null ||
            requestBody.firstName == null || requestBody.lastName == null ||
            requestBody.age == null || requestBody.salary == null ||
            requestBody.email == null || requestBody.jobTitle == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Employee Information, try again!");
        }

        EmployeeImpl employee = new EmployeeImpl();
        employee.setFirstName(requestBody.firstName);
        employee.setLastName(requestBody.lastName);
        employee.setAge(requestBody.age);
        employee.setSalary(requestBody.salary);
        employee.setEmail(requestBody.email);
        employee.setJobTitle(requestBody.jobTitle);

        Employee createdEmployee = service.createEmployee(employee);
        return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);

    }
}
