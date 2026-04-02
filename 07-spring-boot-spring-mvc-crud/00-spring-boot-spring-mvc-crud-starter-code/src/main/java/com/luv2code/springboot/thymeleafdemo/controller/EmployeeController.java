package com.luv2code.springboot.thymeleafdemo.controller;

import com.luv2code.springboot.thymeleafdemo.entity.Employee;
import com.luv2code.springboot.thymeleafdemo.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    // Constructor Injection
    public EmployeeController(EmployeeService theemployeeService) {
        employeeService = theemployeeService;
    }

    // =========================
    // LIST (READ)
    // =========================
    @GetMapping("/list")
    public String listEmployees(Model model) {

        List<Employee> theemployees = employeeService.findAll();

        model.addAttribute("employees", theemployees);

        return "employees/list-employees";
    }

    // =========================
    // SHOW FORM (ADD)
    // =========================
    @GetMapping("/showFormForAdd")
    public String showFormForAdd(Model model) {

        Employee employee = new Employee();

        model.addAttribute("employee", employee);

        return "employees/employee-form";
    }

    // =========================
    // SAVE (CREATE + UPDATE)
    // =========================
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee) {

        employeeService.save(employee);

        return "redirect:/employees/list";
    }

    // =========================
    // SHOW FORM (UPDATE)
    // =========================
    @GetMapping("/showFormForUpdate")
    public String showFormForUpdate(@RequestParam("employeeId") int id,
                                    Model model) {

        Employee employee = employeeService.findById(id);

        model.addAttribute("employee", employee);

        return "employees/employee-form";
    }

    // =========================
    // DELETE
    // =========================
    @GetMapping("/delete")
    public String delete(@RequestParam("employeeId") int id) {

        employeeService.deleteById(id);

        return "redirect:/employees/list";
    }
}