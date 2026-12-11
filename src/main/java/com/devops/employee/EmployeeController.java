
package com.devops.employee;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final List<Employee> employees =
            new ArrayList<>();

    private final AtomicLong counter = new AtomicLong();

    public EmployeeController() {
        employees.add(new Employee(
                counter.incrementAndGet(),
                "Vinay",
                "DevOps",
                45000
        ));

        employees.add(new Employee(
                counter.incrementAndGet(),
                "Rahul",
                "Development",
                50000
        ));
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employees.stream()
                .filter(employee -> employee.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new NoSuchElementException("Employee not found"));
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        employee.setId(counter.incrementAndGet());
        employees.add(employee);
        return employee;
    }
}
