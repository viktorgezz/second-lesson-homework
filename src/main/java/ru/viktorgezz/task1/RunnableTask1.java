package ru.viktorgezz.task1;

import ru.viktorgezz.util.GenerateRandomValues;

import java.util.Arrays;

import static ru.viktorgezz.util.PrinterResult.printResult;

public class RunnableTask1 {

    public static void main(String[] args) {
        ArrayStatistics arrayStatistics = new ArrayStatisticsImpl();
        int[] nums = GenerateRandomValues.generateIntNums(100);
        System.out.println(Arrays.toString(nums));

        System.out.println("\n-----------------");
        printResult(
                "1. Максимальное значение по модулю в массиве:",
                arrayStatistics.findMaxAbsoluteValue(nums)
        );
        printResult(
                "2. Минимальное значение по модулю в массиве:",
                arrayStatistics.findMinAbsoluteValue(nums)
        );
        printResult(
                "3. Среднее значение элементов в массиве:",
                arrayStatistics.calculateAverage(nums)
        );
        arrayStatistics.findLastPositive(nums).ifPresentOrElse(
                value ->
                        System.out.println("4. Последний положительный элемент в массиве: " + value),
                () ->
                        System.out.println("Положительные значения не найдены")
        );
        printResult(
                "5. Найти сумму положительных элементов массива:",
                arrayStatistics.findMaxAbsoluteValue(nums)
        );
        System.out.println("-----------------");
    }


}
