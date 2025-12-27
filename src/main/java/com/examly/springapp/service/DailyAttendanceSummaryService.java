package com.examly.springapp.service;

import com.examly.springapp.model.DailyAttendanceSummary;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface DailyAttendanceSummaryService {
    DailyAttendanceSummary createSummary(DailyAttendanceSummary summary);
    ResponseEntity<Page<DailyAttendanceSummary>> getEmployeeSummary(Long id, int page, int size);
    ResponseEntity<Page<DailyAttendanceSummary>> getEmployeeSummaryByCode(String code, String startDate, String endDate, int page, int size);
}