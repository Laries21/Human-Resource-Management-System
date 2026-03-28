package com.HRMS.controller;

import com.HRMS.entity.Department;
import com.HRMS.service.DepartmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("departments", service.getAll());
        return "department/list";
    }

    @GetMapping("/add")
    public String form(Model model) {
        model.addAttribute("department", new Department());
        return "department/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Department d) {
        service.save(d);
        return "redirect:/departments";
    }
}