package com.klu.skill15;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @GetMapping("/profile")
    public String employeeProfile() {
        return "Welcome to employee profile (EMPLOYEE only)";
    }
}