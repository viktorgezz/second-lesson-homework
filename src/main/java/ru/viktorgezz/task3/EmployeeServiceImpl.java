package ru.viktorgezz.task3;

import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class EmployeeServiceImpl implements EmployeeService {

    @Override
    public List<Employee> filterByAgeGreaterThan(List<Employee> employees, int age) {
        return employees
                .stream()
                .filter(employee -> employee.getAge() > age)
                .collect(Collectors.toList());
    }

    @Override
    public List<Employee> filterByAgeGreaterThan30(List<Employee> employees) {
        return employees
                .stream()
                .filter(employee -> employee.getAge() > 30)
                .collect(Collectors.toList());
    }

    @Override
    public OptionalDouble calculateAverageSalaryByDepartment(List<Employee> employees, String department) {
        return employees
                .stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department))
                .mapToDouble(Employee::getSalary)
                .average();
    }

    @Override
    public List<Employee> sortBySalaryAscending(List<Employee> employees) {
        return employees
                .stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .collect(Collectors.toList());
    }

    @Override
    public List<String> mapToFullNameAndDepartmentStrings(List<Employee> employees) {
        return employees
                .stream()
                .map(e -> String.format("%s - %s",e.getFullName(), e.getDepartment()))
                .collect(Collectors.toList());
    }

    @Override
    public boolean hasEmployeeWithSalaryGreaterThan(List<Employee> employees, double salary) {
        return employees
                .stream()
                .anyMatch(e -> e.getSalary() > salary);
    }

    @Override
    public boolean hasEmployeeWithSalaryGreaterThan100_000(List<Employee> employees) {
        return employees
                .stream()
                .anyMatch(e -> e.getSalary() > 100000);
    }
}
