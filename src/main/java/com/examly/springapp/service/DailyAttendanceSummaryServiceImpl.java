package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import java.time.LocalDate;

@Service
public class DailyAttendanceSummaryServiceImpl
        implements DailyAttendanceSummaryService {

    private final DailyAttendanceSummaryRepository repository;

    public DailyAttendanceSummaryServiceImpl(
            DailyAttendanceSummaryRepository repository) {
        this.repository = repository;
    }

    @Override
    public DailyAttendanceSummary save(DailyAttendanceSummary summary) {
        return repository.save(summary);
    }

    @Override
    public Page<DailyAttendanceSummary> getByCodeAndDate(
            String employeeCode,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable) {

        return repository.findByEmployeeCodeAndDateBetween(
                employeeCode, startDate, endDate, pageable);
    }
}

