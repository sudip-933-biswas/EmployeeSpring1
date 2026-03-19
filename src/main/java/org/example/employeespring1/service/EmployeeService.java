package org.example.employeespring1.service;

import org.example.employeespring1.entity.Employee;
import org.example.employeespring1.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // CREATE
    public Employee saveEmployee(Employee e) {
        return repository.save(e);
    }

    // READ
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // DELETE
    public String deleteEmployee(int id) {
        repository.deleteById(id);
        return "Employee Deleted Successfully";
    }

    // UPDATE
    public Employee updateEmployee(Employee e) {
        return repository.save(e);
    }
}