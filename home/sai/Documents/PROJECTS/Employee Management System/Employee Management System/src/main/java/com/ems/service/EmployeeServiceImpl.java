package com.ems.service;

import com.ems.dto.EmployeeDTO;
import com.ems.exception.DuplicateEmailException;
import com.ems.exception.EmployeeNotFoundException;
import com.ems.model.Employee;
import com.ems.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees");
        return employeeRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Employee getEmployeeById(Long id) {
        logger.info("Fetching employee with ID: {}", id);
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    @Override
    public Employee saveEmployee(EmployeeDTO employeeDTO) {
        logger.info("Saving new employee with email: {}", employeeDTO.getEmail());

        // Check for duplicate email on create
        employeeRepository.findByEmail(employeeDTO.getEmail()).ifPresent(existing -> {
            throw new DuplicateEmailException(employeeDTO.getEmail());
        });

        Employee employee = mapToEntity(employeeDTO);
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, EmployeeDTO employeeDTO) {
        logger.info("Updating employee with ID: {}", id);

        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        // Check for duplicate email on update (excluding current employee)
        if (employeeRepository.existsByEmailAndIdNot(employeeDTO.getEmail(), id)) {
            throw new DuplicateEmailException(employeeDTO.getEmail());
        }

        existing.setName(employeeDTO.getName());
        existing.setDepartment(employeeDTO.getDepartment());
        existing.setSalary(employeeDTO.getSalary());
        existing.setEmail(employeeDTO.getEmail());

        return employeeRepository.save(existing);
    }

    @Override
    public void deleteEmployee(Long id) {
        logger.info("Deleting employee with ID: {}", id);

        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFoundException(id);
        }
        employeeRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employee> searchEmployees(String keyword) {
        logger.info("Searching employees with keyword: {}", keyword);

        if (keyword == null || keyword.trim().isEmpty()) {
            return employeeRepository.findAll();
        }

        // Try to parse as ID first
        try {
            Long id = Long.parseLong(keyword.trim());
            Employee employee = employeeRepository.findById(id).orElse(null);
            return employee != null ? List.of(employee) : List.of();
        } catch (NumberFormatException e) {
            // Not an ID — search by name or department
            return employeeRepository.searchByNameOrDepartment(keyword.trim());
        }
    }

    // ---- Mapper ----

    private Employee mapToEntity(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        employee.setEmail(dto.getEmail());
        return employee;
    }
}
