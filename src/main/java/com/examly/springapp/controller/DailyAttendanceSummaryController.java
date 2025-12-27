package com.examly.springapp.controller;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryService dailyAttendanceSummaryService;

    @PostMapping("/create")
    public DailyAttendanceSummary createSummary(@RequestBody DailyAttendanceSummary summary) {
        return dailyAttendanceSummaryService.createSummary(summary);
    }
    
    @GetMapping("/employee/{id}")
    public ResponseEntity<Page<DailyAttendanceSummary>> getEmployeeSummary(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return dailyAttendanceSummaryService.getEmployeeSummary(id, page, size);
    }
    
    @GetMapping("/employee/code/{code}")
    public ResponseEntity<Page<DailyAttendanceSummary>> getEmployeeSummaryByCode(
            @PathVariable String code,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return dailyAttendanceSummaryService.getEmployeeSummaryByCode(code, startDate, endDate, page, size);
    }
}