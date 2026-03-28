package com.HRMS.service;

import com.HRMS.entity.Payroll;
import java.util.List;

public interface PayrollServ {

    Payroll calculateSalary(Payroll p);

    List<Payroll> getAll();
}