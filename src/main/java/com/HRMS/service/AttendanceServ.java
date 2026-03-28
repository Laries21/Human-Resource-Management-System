package com.HRMS.service;

import com.HRMS.entity.Attendance;
import java.util.List;

public interface AttendanceServ {

    Attendance save(Attendance a);

    List<Attendance> getAll();

    Attendance getById(Long id);

    List<Attendance> getByEmployee(Long employeeId);
}