package com.employee;

public class EmployeeApp {

    public static void main(String[] args) {

        EmployeeManager manager = new EmployeeManager();

        manager.addEmployee(
            new Employee(101, "Arun", "HR", 25000)
        );

        manager.addEmployee(
            new Employee(102, "Priya", "IT", 35000)
        );

        manager.addEmployee(
            new Employee(103, "Rahul", "Finance", 30000)
        );

        System.out.println("EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("--------------------------");

        for (Employee employee : manager.getEmployees()) {
            System.out.println(
                employee.getId() + " " +
                employee.getName() + " " +
                employee.getDepartment() + " " +
                employee.getSalary()
            );
        }

        Employee result = manager.searchEmployee(102);

        if (result != null) {
            System.out.println("Employee Found: " + result.getName());
        }

        manager.deleteEmployee(103);

        System.out.println("Total Employees: " +
            manager.getEmployees().size());
    }
}