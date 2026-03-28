package com.HRMS.service;

import com.HRMS.entity.Department;
import java.util.List;

public interface DepartmentServ {

    Department save(Department d);

    List<Department> getAll();

    Department getById(Long id);

    void delete(Long id);
}