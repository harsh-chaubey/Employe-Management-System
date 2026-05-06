package com.ems.controller;

import com.ems.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final EmployeeService employeeService;

    public HomeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/")
    public String home(Model model) {
        long totalEmployees = employeeService.getAllEmployees().size();
        model.addAttribute("totalEmployees", totalEmployees);
        return "index";
    }
}
