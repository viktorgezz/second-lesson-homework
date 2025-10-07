package ru.viktorgezz.task1;

import java.util.OptionalInt;

import static java.lang.Math.*;

public class ArrayStatisticsImpl implements ArrayStatistics {

    @Override
    public int findMaxAbsoluteValue(int[] nums) {
        validateArray(nums);
        int maxAbs = nums[0];

        for (int num : nums) {
            if (abs(num) > abs(maxAbs)) {
                maxAbs = num;
            }
        }
        return abs(maxAbs);
    }

    @Override
    public int findMinAbsoluteValue(int[] nums) {
        validateArray(nums);
        int minAbs = nums[0];

        for (int num : nums) {
            if (abs(num) < abs(minAbs)) {
                minAbs = num;
            }
        }

        return abs(minAbs);
    }

    @Override
    public double calculateAverage(int[] nums) {
        validateArray(nums);
        double arrange = 0;

        for (int num : nums) {
            arrange += num;
        }

        return round((arrange / nums.length) * 1000.0) / 1000.0;
    }

    @Override
    public OptionalInt findLastPositive(int[] nums) {
        validateArray(nums);

        for (int i = (nums.length-1); i >= 0; i--) {
            if (nums[i] > 0) {
                return OptionalInt.of(nums[i]);
            }
        }

        return OptionalInt.empty();
    }

    @Override
    public long calculateSumOfPositives(int[] nums) {
        validateArray(nums);
        int sum = 0;

        for (int num : nums) {
            if (num > 0) {
                sum += num;
            }
        }
        return sum;
    }

    private void validateArray(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Массив null или размер массива 0");
        }
    }
}
