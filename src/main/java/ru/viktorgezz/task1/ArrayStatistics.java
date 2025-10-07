package ru.viktorgezz.task1;

import java.util.OptionalInt;

public interface ArrayStatistics {

    int findMaxAbsoluteValue(int[] nums);

    int findMinAbsoluteValue(int[] nums);

    double calculateAverage(int[] nums);

    OptionalInt findLastPositive(int[] nums);

    long calculateSumOfPositives(int[] nums);
}
