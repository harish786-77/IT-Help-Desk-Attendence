package com.examly.springapp.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    private final AdminUserService service;

    public AdminUserController(AdminUserService service) {
        this.service = service;
    }

    // ✅ testAddAdmin
    @PostMapping("/create")
    public AdminUser add(@RequestBody AdminUser admin) {
        return service.save(admin);
    }

    // ✅ testGetAdminById
    @GetMapping("/{id}")
    public AdminUser get(@PathVariable Long id) {
        return service.getById(id);
    }

    // ✅ testUpdateAdmin
    @PutMapping("/{id}")
    public AdminUser update(
            @PathVariable Long id,
            @RequestBody AdminUser admin) {
        return service.update(id, admin);
    }

    // ✅ testGetAllAdmins
    @GetMapping
    public List<AdminUser> getAll() {
        return service.getAll();
    }
}

