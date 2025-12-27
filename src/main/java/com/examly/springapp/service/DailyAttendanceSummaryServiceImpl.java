package com.examly.springapp.service;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class DailyAttendanceSummaryServiceImpl implements DailyAttendanceSummaryService {

    @Autowired
    private DailyAttendanceSummaryRepository dailyAttendanceSummaryRepository;

    @Override
    public DailyAttendanceSummary createSummary(DailyAttendanceSummary summary) {
        return dailyAttendanceSummaryRepository.save(summary);
    }

    @Override
    public ResponseEntity<Page<DailyAttendanceSummary>> getEmployeeSummary(Long id, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DailyAttendanceSummary> result = dailyAttendanceSummaryRepository.findAll(pageable);
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity<Page<DailyAttendanceSummary>> getEmployeeSummaryByCode(String code, String startDate, String endDate, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DailyAttendanceSummary> result = dailyAttendanceSummaryRepository
            .findByEmployeeCodeAndDateBetween(code, startDate, endDate, pageable);
        return ResponseEntity.ok(result);
    }
}