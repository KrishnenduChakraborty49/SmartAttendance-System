package com.attendence.attendance_manager.dto;

import lombok.Data;

@Data
public class AttendanceRequest {
    private String studentId;
    private String studentName;
}
