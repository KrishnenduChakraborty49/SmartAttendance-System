package com.attendence.attendance_manager.service;

import com.attendence.attendance_manager.entity.Attendance;
import com.attendence.attendance_manager.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository repository;

    public String markAttendance(String studentId, String name) {
        // Prevent duplicate attendance within the last 1 hour
        boolean alreadyMarked = repository.existsByStudentIdAndTimestampAfter(
                studentId, LocalDateTime.now().minusHours(1));

        if (alreadyMarked) {
            return "Attendance already marked for " + name;
        }

        Attendance attendance = new Attendance();
        attendance.setStudentId(studentId);
        attendance.setStudentName(name);
        attendance.setTimestamp(LocalDateTime.now());
        attendance.setStatus("PRESENT");

        repository.save(attendance);
        return "Attendance Success: " + name;
    }
    public String getAttendanceAsCsv() {
        List<Attendance> records = repository.findAll();

        // Create the header row
        String header = "ID,Student Name,Student ID,Timestamp,Status\n";

        // Map each record to a CSV line
        String data = records.stream()
                .map(r -> String.format("%d,%s,%s,%s,%s",
                        r.getId(), r.getStudentName(), r.getStudentId(), r.getTimestamp(), r.getStatus()))
                .collect(Collectors.joining("\n"));

        return header + data;
    }
}
