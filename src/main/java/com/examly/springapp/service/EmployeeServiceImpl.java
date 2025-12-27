package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;
    public EmployeeServiceImpl(EmployeeRepository repo) { this.repo = repo; }

    public Employee save(Employee e) { return repo.save(e); }
    public Employee getById(Long id) { return repo.findById(id).orElse(null); }
    public List<Employee> getAll() { return repo.findAll(); }
    public Employee update(Long id, Employee e) {
        Employee ex = repo.findById(id).orElse(null);
        if (ex != null) {
            ex.setName(e.getName());
            ex.setDepartment(e.getDepartment());
            ex.setEmail(e.getEmail());
            return repo.save(ex);
        }
        return null;
    }
}

