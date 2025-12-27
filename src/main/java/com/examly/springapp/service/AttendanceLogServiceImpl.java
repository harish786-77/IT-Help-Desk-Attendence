package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {

    private final AttendanceLogRepository repo;

    public AttendanceLogServiceImpl(AttendanceLogRepository repo) {
        this.repo = repo;
    }

    @Override
    public AttendanceLog save(AttendanceLog log) {
        return repo.save(log);
    }

    @Override
    public AttendanceLog update(Long id, AttendanceLog log) {
        AttendanceLog existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setCheckOutTime(log.getCheckOutTime());
            return repo.save(existing);
        }
        return null;
    }

    @Override
    public List<AttendanceLog> getAll() {
        return repo.findAll();
    }
}

