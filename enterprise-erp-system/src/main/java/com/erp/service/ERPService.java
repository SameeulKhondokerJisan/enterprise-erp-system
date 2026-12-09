package com.erp.service;

import com.erp.entity.*;
import com.erp.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

import java.util.List;

@Service
public class ERPService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;
    private final PayrollRepository payrollRepository;
    private final ProjectRepository projectRepository;

    public ERPService(DepartmentRepository departmentRepository,
                      EmployeeRepository employeeRepository,
                      AttendanceRepository attendanceRepository,
                      PayrollRepository payrollRepository,
                      ProjectRepository projectRepository) {

        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
        this.attendanceRepository = attendanceRepository;
        this.payrollRepository = payrollRepository;
        this.projectRepository = projectRepository;
    }

    // Create methods clear any id sent by the client: save() would otherwise overwrite that record.

    public Department addDepartment(Department d){
        d.setId(null);
        return departmentRepository.save(d);
    }

    public List<Department> getDepartments(){
        return departmentRepository.findAll();
    }

    public Employee addEmployee(Employee e){
        e.setId(null);
        return employeeRepository.save(e);
    }

    public List<Employee> getEmployees(){
        return employeeRepository.findAll();
    }

    public Attendance addAttendance(Attendance a){
        a.setId(null);
        return attendanceRepository.save(a);
    }

    public List<Attendance> getAttendance(){
        return attendanceRepository.findAll();
    }

    /** Stores a payroll record with the total computed as basic salary plus bonus. */
    public Payroll addPayroll(Payroll p){
        p.setId(null);
        BigDecimal bonus = p.getBonus() == null ? BigDecimal.ZERO : p.getBonus();
        p.setBonus(bonus);
        p.setTotalSalary(p.getBasicSalary().add(bonus));
        return payrollRepository.save(p);
    }

    public List<Payroll> getPayroll(){
        return payrollRepository.findAll();
    }

    public Project addProject(Project p){
        p.setId(null);
        return projectRepository.save(p);
    }

    public List<Project> getProjects(){
        return projectRepository.findAll();
    }

}