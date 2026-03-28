package com.HRMS.repository;

import com.HRMS.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    // 🔥 Get attendance by employee
    List<Attendance> findByEmployeeId(Long employeeId);
}