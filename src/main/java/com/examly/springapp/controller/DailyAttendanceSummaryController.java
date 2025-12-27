package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.data.domain.PageRequest;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;

import java.time.LocalDate;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    private final DailyAttendanceSummaryService service;

    public DailyAttendanceSummaryController(
            DailyAttendanceSummaryService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public DailyAttendanceSummary create(
            @RequestBody DailyAttendanceSummary d) {
        return service.save(d);
    }

    @GetMapping("/employee/code/{empCode}")
public Page<DailyAttendanceSummary> getByEmployeeCode(
        @PathVariable String empCode,
        @RequestParam LocalDate startDate,
        @RequestParam LocalDate endDate,
        @RequestParam int page,
        @RequestParam int size) {

    Pageable pageable = PageRequest.of(page, size);
    return service.getByCodeAndDate(empCode, startDate, endDate, pageable);
}

    @GetMapping("/employee/{id}")
    public Page<DailyAttendanceSummary> getByEmployee(
            @PathVariable String id,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                    LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                    LocalDate endDate,
            @RequestParam int page,
            @RequestParam int size) {

       
        if (startDate == null) {
            startDate = LocalDate.now().minusMonths(1);
        }
        if (endDate == null) {
            endDate = LocalDate.now();
        }

        Pageable pageable = PageRequest.of(page, size);
        return service.getByCodeAndDate(id, startDate, endDate, pageable);
    }


  
}