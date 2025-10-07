package ru.viktorgezz.task2.sorting;

import java.util.ArrayList;
import java.util.List;

// O(nlog2n)
public class MergeSorting implements Sorting {

    @Override
    public List<Double> sort(List<Double> nums) {
        if (!needsSorting(nums)) {
            return List.of();
        }

        List<Double> listToSort = new ArrayList<>(nums);

        return mergeSort(listToSort);
    }

    private List<Double> mergeSort(List<Double> list) {
        if (list.size() == 1) {
            return list;
        }

        final int middle = list.size() / 2;

        List<Double> listLeft = new ArrayList<>(list.subList(0, middle));
        List<Double> listRight = new ArrayList<>(list.subList(middle, list.size()));

        listLeft = sort(listLeft);
        listRight = sort(listRight);

        return mergeArray(listLeft, listRight);
    }

    private List<Double> mergeArray(List<Double> listLeft, List<Double> listRight) {
        final int sizeMerge = listLeft.size() + listRight.size();
        List<Double> result = new ArrayList<>(sizeMerge);

        int indexLeft = 0, indexRight = 0;

        while (indexLeft < listLeft.size() && indexRight < listRight.size()) {
            if (listLeft.get(indexLeft) < listRight.get(indexRight)) {
                result.add(listLeft.get(indexLeft));
                indexLeft++;
            } else {
                result.add(listRight.get(indexRight));
                indexRight++;
            }
        }

        while (indexLeft < listLeft.size()) {
            result.add(listLeft.get(indexLeft));
            indexLeft++;
        }

        while (indexRight < listRight.size()) {
            result.add(listRight.get(indexRight));
            indexRight++;
        }

        return result;
    }
}
