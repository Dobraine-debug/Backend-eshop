package se.yrgo.controller;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import se.yrgo.domain.Employee;
import se.yrgo.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> getEmployeesByName(@RequestParam(required = false) String name) {
        return employeeService.getEmployeeByName(name);
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @GetMapping("/user/{username}")
    public Optional<Employee> getEmployeeByUsername(@PathVariable String username){
        return employeeService.getEmployeeByUsername(username);
    }
}
