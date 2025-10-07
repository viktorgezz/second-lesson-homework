package ru.viktorgezz.task2.sorting;

import java.util.Collections;
import java.util.List;

// O(n*log*n)
public class QuickSorting extends ASorting implements Sorting{

    @Override
    protected void complete(List<Double> list) {
        quickSort(list, 0, list.size() - 1);
    }

    private void quickSort(List<Double> list, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(list, low, high);

            quickSort(list, low, pivotIndex-1);
            quickSort(list, pivotIndex+1, high);
        }
    }

    private int partition(List<Double> list, int low, int high) {
        final int middle = low + (high - low) / 2;
        final double pivot = list.get(middle);

        Collections.swap(list, middle, high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (list.get(j) < pivot) {
                i++;
                Collections.swap(list, i, j);
            }
        }

        Collections.swap(list, i+1, high);

        return i+1;
    }
}
