package ru.viktorgezz.task3;

import java.util.List;
import java.util.OptionalDouble;

public interface EmployeeService {

    List<Employee> filterByAgeGreaterThan(List<Employee> employees, int age);

    List<Employee> filterByAgeGreaterThan30(List<Employee> employees);

    OptionalDouble calculateAverageSalaryByDepartment(List<Employee> employees, String department);

    List<Employee> sortBySalaryAscending(List<Employee> employees);

    List<String> mapToFullNameAndDepartmentStrings(List<Employee> employees);

    boolean hasEmployeeWithSalaryGreaterThan(List<Employee> employees, double salary);

    boolean hasEmployeeWithSalaryGreaterThan100_000(List<Employee> employees);
}
