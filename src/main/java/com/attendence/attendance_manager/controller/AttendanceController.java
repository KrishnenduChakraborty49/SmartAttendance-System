package com.attendence.attendance_manager.controller;

import com.attendence.attendance_manager.dto.AttendanceRequest;
import com.attendence.attendance_manager.service.AttendanceService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/mark")
    public String mark(@RequestBody AttendanceRequest request) {
        return attendanceService.markAttendance(request.getStudentId(), request.getStudentName());
    }
    @GetMapping("/export")
    public void exportToCSV(HttpServletResponse response) throws IOException {
        // Set file name and type
        String fileName = "attendance_report.csv";
        response.setContentType("text/csv");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"");

        // Write the CSV data to the response stream
        String csvData = attendanceService.getAttendanceAsCsv();
        response.getWriter().write(csvData);
    }
}
