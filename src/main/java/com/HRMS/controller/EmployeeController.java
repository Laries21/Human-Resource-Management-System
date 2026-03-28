package com.HRMS.controller;

import com.HRMS.entity.Department;
import com.HRMS.entity.Employee;
import com.HRMS.service.EmployeeService;
import com.HRMS.service.DepartmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("employees", employeeService.getAll());
        return "employee/list";
    }

    @GetMapping("/add")
    public String form(Model model) {

        Employee emp = new Employee();
        emp.setDepartment(new Department()); // 🔥 MUST ADD THIS

        model.addAttribute("employee", emp);
        model.addAttribute("departments", departmentService.getAll());

        return "employee/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Employee e,
                       @RequestParam("departmentId") Long deptId) {

        Department dept = departmentService.getById(deptId);
        e.setDepartment(dept);

        employeeService.save(e);

        return "redirect:/employees";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        employeeService.delete(id);
        return "redirect:/employees";
    }
}