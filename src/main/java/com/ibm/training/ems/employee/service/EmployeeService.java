package com.ibm.training.ems.employee.service;

import com.ibm.training.ems.employee.model.Employee;
import com.ibm.training.ems.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Business logic layer for Employee — owned by the Service Engineer on Team Employee.
 *
 * TODO (Lab): Add a method `List<Employee> getByDesignation(String designation)` that filters in-memory using the repository's findAll().
 */
@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Optional<Employee> getById(Long id) {
        return repository.findById(id);
    }

    public Employee create(Employee item) {
        return repository.save(item);
    }

    public Employee update(Long id, Employee updated) {
        updated.setId(id);
        return repository.save(updated);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    // Add your new method here.

}
