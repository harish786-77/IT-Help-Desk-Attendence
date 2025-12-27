package com.examly.springapp.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Employee;
import com.examly.springapp.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;
    public EmployeeController(EmployeeService service) { this.service = service; }

    @PostMapping
    public Employee add(@RequestBody Employee e) { return service.save(e); }

    @GetMapping("/{id}")
    public Employee get(@PathVariable Long id) { return service.getById(id); }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee e) {
        return service.update(id, e);
    }

    @GetMapping
    public List<Employee> getAll() { return service.getAll(); }
}

