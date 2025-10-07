package ru.viktorgezz.task2.sorting;

import java.util.List;

public interface Sorting {

    List<Double> sort(List<Double> nums);

    default boolean needsSorting(List<Double> nums) {
        return nums != null && !nums.isEmpty();
    }
}
