package com.HRMS.service;

import com.HRMS.entity.Employee;
import java.util.List;

public interface EmployeeServ {

    Employee save(Employee e);

    List<Employee> getAll();

    Employee getById(Long id);

    void delete(Long id);
}