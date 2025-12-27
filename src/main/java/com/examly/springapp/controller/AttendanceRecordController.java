package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/attendance-record")
public class AttendanceRecordController {

    @RequestMapping("/all")
    public String getAll() {
        return "Attendance Records";
    }
}

