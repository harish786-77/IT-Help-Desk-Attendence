package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.AdminUser;

public interface AdminUserService {

    AdminUser save(AdminUser admin);
    AdminUser getById(Long id);
    AdminUser update(Long id, AdminUser admin);
    List<AdminUser> getAll();
}

