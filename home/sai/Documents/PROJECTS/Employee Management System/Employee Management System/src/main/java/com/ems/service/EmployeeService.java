package com.ems.service;

import com.ems.dto.EmployeeDTO;
import com.ems.model.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee saveEmployee(EmployeeDTO employeeDTO);

    Employee updateEmployee(Long id, EmployeeDTO employeeDTO);

    void deleteEmployee(Long id);

    List<Employee> searchEmployees(String keyword);
}
