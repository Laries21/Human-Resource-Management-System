package com.HRMS.service;

import com.HRMS.entity.Payroll;
import com.HRMS.repository.PayrollRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PayrollService implements PayrollServ {

    @Autowired
    private PayrollRepository repo;

    @Override
    public Payroll calculateSalary(Payroll p) {

        double net = p.getBasic() + p.getHra() - p.getDeductions();

        p.setNetSalary(net);

        return repo.save(p);
    }

    @Override
    public List<Payroll> getAll() {
        return repo.findAll();
    }
}