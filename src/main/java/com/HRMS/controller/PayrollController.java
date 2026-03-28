package com.HRMS.controller;

import com.HRMS.entity.Payroll;
import com.HRMS.entity.Employee;
import com.HRMS.service.PayrollServ;
import com.HRMS.service.EmployeeServ;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payroll")
public class PayrollController {

    @Autowired
    private PayrollServ service;

    @Autowired
    private EmployeeServ employeeService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "payroll/list";
    }

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("payroll", new Payroll());
        return "payroll/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Payroll p, Model model) {

        Long empId = p.getEmployee().getId();
        Employee emp = employeeService.getById(empId);

        // ✅ VALIDATION
        if (emp == null) {
            model.addAttribute("error", "Invalid Employee ID!");
            model.addAttribute("list", service.getAll());
            return "payroll/list";
        }

        p.setEmployee(emp);

        service.calculateSalary(p);

        return "redirect:/payroll";
    }
}