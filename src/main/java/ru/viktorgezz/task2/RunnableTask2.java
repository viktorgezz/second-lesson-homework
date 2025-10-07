package ru.viktorgezz.task2;

import ru.viktorgezz.util.GenerateRandomValues;
import ru.viktorgezz.task2.sorting.*;

import java.util.ArrayList;

public class RunnableTask2 {

    public static void main(String[] args) {
        ArrayList<Double> nums = GenerateRandomValues.generateDoubleArrayList(10);

        System.out.println("\n------------");
        System.out.println(nums);

        Sorting sorting = new SelectionSorting();

        System.out.println(sorting.sort(nums));
        System.out.println(nums);
        System.out.println("------------");
    }
}
