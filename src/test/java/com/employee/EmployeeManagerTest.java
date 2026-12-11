package com.employee;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class EmployeeManagerTest {

    @Test
    void testAddEmployee() {
        EmployeeManager manager = new EmployeeManager();
        manager.addEmployee(
            new Employee(101, "Arun", "HR", 25000)
        );
        assertEquals(1, manager.getEmployees().size());
    }

    @Test
    void testSearchEmployee() {
        EmployeeManager manager = new EmployeeManager();
        manager.addEmployee(
            new Employee(102, "Priya", "IT", 35000)
        );
        assertEquals("Priya",
            manager.searchEmployee(102).getName());
    }

    @Test
    void testDeleteEmployee() {
        EmployeeManager manager = new EmployeeManager();
        manager.addEmployee(
            new Employee(103, "Rahul", "Finance", 30000)
        );
        assertTrue(manager.deleteEmployee(103));
        assertEquals(0, manager.getEmployees().size());
    }

    @Test
    void testSearchMissingEmployee() {
        EmployeeManager manager = new EmployeeManager();
        assertNull(manager.searchEmployee(999));
    }
}