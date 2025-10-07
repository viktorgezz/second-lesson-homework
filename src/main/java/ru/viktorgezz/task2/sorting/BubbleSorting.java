package ru.viktorgezz.task2.sorting;

import java.util.Collections;
import java.util.List;

// O(n^2)
public class BubbleSorting extends ASorting implements Sorting{

    @Override
    protected void complete(List<Double> list) {
        bubbleSort(list);
    }

    private void bubbleSort(List<Double> list) {
        int size = list.size();
        boolean swapped;

        for (int i = 0; i < size - 1; i++) {
            swapped = false;
            for (int j = 0; j < size - i - 1; j++) {
                if (list.get(j) > list.get(j+1)) {
                    Collections.swap(list, j, j+1);
                    swapped=true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }
}
