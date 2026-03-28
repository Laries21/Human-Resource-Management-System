package com.HRMS.service;

import com.HRMS.entity.Department;
import com.HRMS.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService implements DepartmentServ {

    @Autowired
    private DepartmentRepository repo;

    @Override
    public Department save(Department d) {
        return repo.save(d);
    }

    @Override
    public List<Department> getAll() {
        return repo.findAll();
    }

    @Override
    public Department getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}