package com.example.employeejwt.service;

import com.example.employeejwt.model.Employee;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class EmployeeService {

    public List<Employee> getAllEmployees() {
        return Arrays.asList(
                new Employee(1, "John Doe", "ROLE_ADMIN"),
                new Employee(2, "Jane Smith", "ROLE_USER")
        );
    }
}
