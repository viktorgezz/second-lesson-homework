package ru.viktorgezz.task2.sorting;

import java.util.List;

// O(n^2)
public class InsertionSorting extends ASorting implements Sorting {

    @Override
    protected void complete(List<Double> list) {
        insertionSort(list);
    }

    private void insertionSort(List<Double> list) {
        for (int i = 1; i < list.size(); i++) {
            Double key = list.get(i);
            int j = i - 1;

            while (j >= 0 && list.get(j) > key) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }

            list.set(j + 1, key);
        }
    }
}
