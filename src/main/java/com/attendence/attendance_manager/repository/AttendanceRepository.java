package com.attendence.attendance_manager.repository;

import com.attendence.attendance_manager.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    // This allows you to check if a student was already marked today
    boolean existsByStudentIdAndTimestampAfter(String studentId, LocalDateTime time);
}
