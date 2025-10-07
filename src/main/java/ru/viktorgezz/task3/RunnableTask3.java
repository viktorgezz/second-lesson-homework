package ru.viktorgezz.task3;

import ru.viktorgezz.util.GenerateRandomValues;

import java.util.List;

import static ru.viktorgezz.util.PrinterResult.printResult;

public class RunnableTask3 {

    public static void main(String[] args) {
        EmployeeService employeeService = new EmployeeServiceImpl();

        List<Employee> employees = GenerateRandomValues.generateEmployees(0);
        System.out.println(employees);

        final String department = "Бухгалтерия";

        System.out.println("\n---------------");
        printResult(
                "Сотрудники, кто старше 30 лет:",
                employeeService.filterByAgeGreaterThan30(employees)
        );
        printResult(
                "Средняя зарплата всех сотрудников отдела в указанном департаменте:",
                employeeService.calculateAverageSalaryByDepartment(employees, department).orElse(0.0)
                );
        printResult(
                "Отсортированный список сотрудников по возрастанию зарплаты",
                employeeService.sortBySalaryAscending(employees)
        );
        printResult(
                "Список сотрудников в список строк вида Имя - Отдел",
                employeeService.mapToFullNameAndDepartmentStrings(employees)
        );
        printResult(
                "Определение, есть ли хотя бы один сотрудник с зарплатой более 100000.00",
                employeeService.hasEmployeeWithSalaryGreaterThan100_000(employees)
        );
        System.out.println("---------------");
    }
}
