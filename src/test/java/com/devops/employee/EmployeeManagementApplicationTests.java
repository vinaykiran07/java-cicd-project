
package com.devops.employee;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class EmployeeManagementApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void employeeObjectShouldContainCorrectDetails() {

        Employee employee = new Employee(
                1L,
                "Vinay",
                "DevOps",
                45000
        );

        assertEquals(1L, employee.getId());
        assertEquals("Vinay", employee.getName());
        assertEquals("DevOps", employee.getDepartment());
        assertEquals(45000, employee.getSalary());
        assertNotNull(employee);
    }
}

