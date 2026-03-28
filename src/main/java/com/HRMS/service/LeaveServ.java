package com.HRMS.service;

import com.HRMS.entity.Leave;
import java.util.List;

public interface LeaveServ {

   
    Leave save(Leave l);


    List<Leave> getAll();

    
    Leave getById(Long id);

  
    List<Leave> getByEmployee(Long employeeId);
}