package ru.viktorgezz.task2.sorting;

import java.util.Collections;
import java.util.List;

// O(n^2)
public class SelectionSorting extends ASorting implements Sorting {

    @Override
    protected void complete(List<Double> list) {
        selectSort(list);
    }

    private void selectSort(List<Double> list) {
        for (int i = 0; i < list.size(); i++) {
            int position = i;
            Double min = list.get(i);

            for (int j = i+1; j < list.size(); j++) {
                if (list.get(j) < min) {
                    position=j;
                    min=list.get(j);
                }
            }

            Collections.swap(list, position, i);
        }
    }
}
