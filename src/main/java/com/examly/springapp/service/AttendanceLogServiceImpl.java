package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {

    @Autowired
    private AttendanceLogRepository attendanceLogRepository;

    @Override
    public AttendanceLog addAttendanceLog(AttendanceLog attendanceLog) {
        return attendanceLogRepository.save(attendanceLog);
    }

    @Override
    public AttendanceLog updateAttendanceLog(Long id, AttendanceLog attendanceLog) {
        AttendanceLog existing = attendanceLogRepository.findById(id).orElse(null);
        if (existing != null) {
            if (attendanceLog.getCheckOutTime() != null) {
                existing.setCheckOutTime(attendanceLog.getCheckOutTime());
            }
            if (attendanceLog.getCheckInTime() != null) {
                existing.setCheckInTime(attendanceLog.getCheckInTime());
            }
            if (attendanceLog.getEmployeeCode() != null) {
                existing.setEmployeeCode(attendanceLog.getEmployeeCode());
            }
            if (attendanceLog.getDate() != null) {
                existing.setDate(attendanceLog.getDate());
            }
            return attendanceLogRepository.save(existing);
        }
        return null;
    }

    @Override
    public List<AttendanceLog> getAllAttendanceLogs() {
        return attendanceLogRepository.findAll();
    }
}