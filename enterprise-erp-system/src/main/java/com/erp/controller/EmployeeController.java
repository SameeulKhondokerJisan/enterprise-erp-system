package com.erp.controller;

import com.erp.entity.Employee;
import com.erp.service.ERPService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/erp")
public class EmployeeController {

    private final ERPService service;

    public EmployeeController(ERPService service) {
        this.service = service;
    }

    @PostMapping("/employees")
    @ResponseStatus(HttpStatus.CREATED)
    public Employee createEmployee(@Valid @RequestBody Employee employee) {
        return service.addEmployee(employee);
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return service.getEmployees();
    }
}
