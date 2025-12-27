package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Employee;

public interface EmployeeService {
    Employee save(Employee e);
    Employee getById(Long id);
    List<Employee> getAll();
    Employee update(Long id, Employee e);
}

