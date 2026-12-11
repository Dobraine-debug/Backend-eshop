package se.yrgo.service;

import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import se.yrgo.data.EmployeeRepository;
import se.yrgo.domain.Employee;
import se.yrgo.exception.EmployeeNotFoundException;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeRepository employeeRepo;

    public EmployeeServiceImpl(EmployeeRepository employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepo.findById(id).orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    @Override
    @GetMapping("/name")
    public List<Employee> getEmployeeByName(String name) {
        if (name == null || name.isBlank()) {
            return employeeRepo.findAll();
        }
        return employeeRepo.findByNameContainingIgnoreCase(name.trim());
    }

    @Override
    public Optional<Employee> getEmployeeByUsername(String username) {
        return employeeRepo.findEmployeeByUsername(username);
    }
}
