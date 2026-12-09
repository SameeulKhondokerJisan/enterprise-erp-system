package com.erp.controller;

import com.erp.entity.Attendance;
import com.erp.entity.Department;
import com.erp.entity.Payroll;
import com.erp.entity.Project;
import com.erp.service.ERPService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Departments, attendance, payroll and projects (employees are in EmployeeController). */
@RestController
@RequestMapping("/erp")
public class ErpController {

    private final ERPService service;

    public ErpController(ERPService service) {
        this.service = service;
    }

    @PostMapping("/departments")
    @ResponseStatus(HttpStatus.CREATED)
    public Department addDepartment(@Valid @RequestBody Department department) {
        return service.addDepartment(department);
    }

    @GetMapping("/departments")
    public List<Department> departments() {
        return service.getDepartments();
    }

    @PostMapping("/attendance")
    @ResponseStatus(HttpStatus.CREATED)
    public Attendance addAttendance(@Valid @RequestBody Attendance attendance) {
        return service.addAttendance(attendance);
    }

    @GetMapping("/attendance")
    public List<Attendance> attendance() {
        return service.getAttendance();
    }

    @PostMapping("/payroll")
    @ResponseStatus(HttpStatus.CREATED)
    public Payroll addPayroll(@Valid @RequestBody Payroll payroll) {
        return service.addPayroll(payroll);
    }

    @GetMapping("/payroll")
    public List<Payroll> payroll() {
        return service.getPayroll();
    }

    @PostMapping("/projects")
    @ResponseStatus(HttpStatus.CREATED)
    public Project addProject(@Valid @RequestBody Project project) {
        return service.addProject(project);
    }

    @GetMapping("/projects")
    public List<Project> projects() {
        return service.getProjects();
    }
}
