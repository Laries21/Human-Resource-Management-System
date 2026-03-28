package com.HRMS.service;

import com.HRMS.entity.Department;
import com.HRMS.entity.Employee;
import com.HRMS.repository.DepartmentRepository;
import com.HRMS.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService implements EmployeeServ {
     @Autowired
    private  EmployeeRepository repo;

     @Autowired
     private DepartmentRepository departmentRepo;
     

     @Override
     public Employee save(Employee e) {
    	 
         Long deptId = e.getDepartment().getId();

         Department dept = departmentRepo.findById(deptId).orElse(null);

         e.setDepartment(dept);  // ✅ set managed entity

         return repo.save(e);
     }

     @Override
     public List<Employee> getAll() {
         return repo.findAll();
     }

     @Override
     public Employee getById(Long id) {
         return repo.findById(id).orElse(null);
     }

     @Override
     public void delete(Long id) {
         repo.deleteById(id);
     }

}