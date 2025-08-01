package example.category3;

import java.util.*;
import java.util.stream.Collectors;

public class StreamOperations {

        /*
        You are given a list of Employee objects. Each Employee has the following attributes:
            id (int)
            name (String)
            age (int)
            department (String)
            salary (double)

            1. Find all employees who are older than 30.
            2. Create a list of employee names from the filtered list.
            3. Sort the filtered employees by their salary in descending order.
            4. Calculate the total salary of all employees in the filtered list.
            5. Group the employees by their department.
            6. Find the employee with the highest salary.

            Your task is to perform the above operations using the Java Stream API:
         */


    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "John Doe", 25, "HR", 50000),
                new Employee(2, "Jane Smith", 35, "Finance", 75000),
                new Employee(3, "Peter Johnson", 45, "IT", 120000),
                new Employee(4, "Lucy Brown", 32, "Finance", 80000),
                new Employee(5, "Mike Davis", 28, "IT", 60000)
        );

        // 1. Filter employees older than 30
        List<Employee> filteredEmployees = employees.stream()
                .filter(e -> e.age() > 30)
                .toList();

        // 2. Map to employee names
        List<String> employeeNames = filteredEmployees.stream()
                .map(Employee::name)
                .toList();

        // 3. Sort by salary in descending order
        List<Employee> sortedEmployees = filteredEmployees.stream()
                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .toList();

        // 4. Calculate total salary
        double totalSalary = filteredEmployees.stream()
                .mapToDouble(Employee::salary)
                .sum();

        // 5. Group by department
        Map<String, List<Employee>> employeesByDepartment = filteredEmployees.stream()
                .collect(Collectors.groupingBy(Employee::department));

        // 6. Find employee with highest salary
        Optional<Employee> highestSalaryEmployee = filteredEmployees.stream()
                .max(Comparator.comparingDouble(Employee::salary));

        // Output results
        System.out.println("Filtered Employees: " + filteredEmployees);
        System.out.println("Employee Names: " + employeeNames);
        System.out.println("Sorted Employees: " + sortedEmployees);
        System.out.println("Total Salary: " + totalSalary);
        System.out.println("Employees by Department: " + employeesByDepartment);
        highestSalaryEmployee.ifPresent(e -> System.out.println("Highest Salary Employee: " + e));
    }
}

record Employee(int id, String name, int age, String department, double salary) {
}

