package com.example.session02.repository;


import com.example.session02.model.entity.Employee;
import org.springframework.stereotype.Repository;


import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository {

    private final List<Employee> employees = new ArrayList<>();
    private long autoId = 1;

    public List<Employee> findAll() {
        return employees;
    }

    public Employee findById(Long id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Employee save(Employee employee) {
        employee.setId(autoId++);
        employees.add(employee);
        return employee;
    }

    public Employee update(Long id, Employee newEmployee) {
        Employee old = findById(id);
        if (old != null) {
            old.setFullName(newEmployee.getFullName());
            old.setEmail(newEmployee.getEmail());
            old.setDepartment(newEmployee.getDepartment());
        }
        return old;
    }

    public boolean delete(Long id) {
        return employees.removeIf(e -> e.getId().equals(id));
    }
}

