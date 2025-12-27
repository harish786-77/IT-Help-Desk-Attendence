package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.DailyAttendanceSummary;
import java.time.LocalDate;

public interface DailyAttendanceSummaryService {

    DailyAttendanceSummary save(DailyAttendanceSummary summary);

    Page<DailyAttendanceSummary> getByCodeAndDate(
            String employeeCode,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );
}

