package com.HRMS.service;

import com.HRMS.entity.Attendance;
import com.HRMS.repository.AttendanceRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService implements AttendanceServ {

    @Autowired
    private AttendanceRepository repo;

  
    @Override
    public Attendance save(Attendance a) {
        return repo.save(a);
    }

    
    @Override
    public List<Attendance> getAll() {
        return repo.findAll();
    }

 
    @Override
    public Attendance getById(Long id) {
        return repo.findById(id).orElse(null);
    }

   
    @Override
    public List<Attendance> getByEmployee(Long employeeId) {
        return repo.findByEmployeeId(employeeId);
    }
}