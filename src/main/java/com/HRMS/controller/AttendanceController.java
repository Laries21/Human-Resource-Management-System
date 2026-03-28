package com.HRMS.controller;

import com.HRMS.entity.Attendance;
import com.HRMS.entity.Employee;
import com.HRMS.service.AttendanceService;
import com.HRMS.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService service;

    @Autowired
    private EmployeeService employeeService;

    // ✅ LIST PAGE
    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "attendance/list";
    }

    // ✅ CLOCK IN (SAVE)
    @PostMapping("/save")
    public String save(@ModelAttribute Attendance a, Model model) {

        Long empId = a.getEmployee().getId();

        Employee emp = employeeService.getById(empId);

        if (emp == null) {
            model.addAttribute("error", "Invalid Employee ID!");
            model.addAttribute("list", service.getAll());
            return "attendance/list";
        }

        a.setEmployee(emp);

        // 🔥 SET CLOCK IN HERE ONLY
        a.setClockIn(java.time.LocalDateTime.now());

        service.save(a);

        return "redirect:/attendance";
    }

    // ✅ CLOCK OUT
    @PostMapping("/clockout")
    public String clockOut(@RequestParam("id") Long id) {

        Attendance a = service.getById(id);

        if (a != null) {
            a.setClockOut(java.time.LocalDateTime.now());
            service.save(a);
        }

        return "redirect:/attendance";
    }
}