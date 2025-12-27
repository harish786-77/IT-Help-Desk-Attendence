package com.examly.springapp.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {

    private final AttendanceLogService service;

    public AttendanceLogController(AttendanceLogService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AttendanceLog> addAttendance(@RequestBody AttendanceLog log) {
        AttendanceLog saved = service.save(log);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceLog> updateAttendance(
            @PathVariable Long id,
            @RequestBody AttendanceLog log) {

        AttendanceLog updated = service.update(id, log);
        return ResponseEntity.ok(updated);
    }

    @GetMapping
    public List<AttendanceLog> getAll() {
        return service.getAll();
    }
}

