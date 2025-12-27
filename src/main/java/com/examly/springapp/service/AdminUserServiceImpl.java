package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

@Service
public class AdminUserServiceImpl implements AdminUserService {

    private final AdminUserRepository repo;

    public AdminUserServiceImpl(AdminUserRepository repo) {
        this.repo = repo;
    }

    public AdminUser save(AdminUser admin) {
        return repo.save(admin);
    }

    public AdminUser getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public AdminUser update(Long id, AdminUser admin) {
        AdminUser existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setUsername(admin.getUsername());
            existing.setPassword(admin.getPassword());
            return repo.save(existing);
        }
        return null;
    }

    public List<AdminUser> getAll() {
        return repo.findAll();
    }
}

