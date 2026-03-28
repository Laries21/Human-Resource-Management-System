package com.HRMS.controller;

import com.HRMS.entity.Leave;
import com.HRMS.entity.Employee;
import com.HRMS.service.LeaveServ;
import com.HRMS.service.EmployeeServ;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveServ service;

    @Autowired
    private EmployeeServ employeeService;

    // ✅ LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "leave/list";
    }

    // ✅ FORM
    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("leave", new Leave());
        return "leave/form";
    }

  
    @PostMapping("/save")
    public String save(@ModelAttribute Leave l, Model model) {

        
        if (l.getEmployee() == null || l.getEmployee().getId() == null) {
            model.addAttribute("error", "Employee ID required");
            model.addAttribute("list", service.getAll());
            return "leave/list";
        }

        Long empId = l.getEmployee().getId();
        Employee emp = employeeService.getById(empId);

        if (emp == null) {
            model.addAttribute("error", "Invalid Employee ID");
            model.addAttribute("list", service.getAll());
            return "leave/list";
        }

        l.setEmployee(emp);

       
        l.setStatus("Pending");

        service.save(l);

        return "redirect:/leave";
    }

    
    @PostMapping("/approve")
    public String approve(@RequestParam("id") Long id) {

        Leave l = service.getById(id);

        if (l != null) {
            l.setStatus("Approved");
            service.save(l);
        }

        return "redirect:/leave";
    }

    
    @PostMapping("/reject")
    public String reject(@RequestParam("id") Long id) {

        Leave l = service.getById(id);

        if (l != null) {
            l.setStatus("Rejected");
            service.save(l);
        }

        return "redirect:/leave";
    }
}