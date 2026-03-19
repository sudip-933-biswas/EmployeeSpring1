package org.example.employeespring1.controller;

import org.example.employeespring1.entity.Employee;
import org.example.employeespring1.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeViewController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("list", service.getAllEmployees());
        return "index";
    }

    @PostMapping("/saveEmployee")
    public String save(Employee e) {
        service.saveEmployee(e);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.deleteEmployee(id);
        return "redirect:/";
    }
}