package com.HRMS.service;

import com.HRMS.entity.Leave;
import com.HRMS.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService implements LeaveServ {

    @Autowired
    private LeaveRepository repo;

    @Override
    public Leave save(Leave l) {
        return repo.save(l);
    }

    @Override
    public List<Leave> getAll() {
        return repo.findAll();
    }

    @Override
    public Leave getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Leave> getByEmployee(Long employeeId) {
        return repo.findByEmployee_Id(employeeId);
    }
}
