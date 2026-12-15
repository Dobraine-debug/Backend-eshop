package se.yrgo.service;

import java.util.Optional;
import se.yrgo.domain.Employee;

import java.util.List;

public interface EmployeeService {
    Employee getEmployeeById(Long id);
    List<Employee> getEmployeeByName(String name);
    Optional<Employee> getEmployeeByUsername(String username);

}
