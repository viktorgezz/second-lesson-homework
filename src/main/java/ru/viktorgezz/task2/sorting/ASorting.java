package ru.viktorgezz.task2.sorting;

import java.util.ArrayList;
import java.util.List;

public abstract class ASorting {

    public List<Double> sort(List<Double> nums) {
        if (!needsSorting(nums)) {
            return List.of();
        }

        List<Double> listToSort = new ArrayList<>(nums);
        complete(listToSort);

        return listToSort;
    }

    abstract protected void complete(List<Double> list);

    private boolean needsSorting(List<Double> nums) {
        return nums != null && !nums.isEmpty();
    }
}
