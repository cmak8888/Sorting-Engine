package com.sortingengine.sortingengine.src.main.java.service;

import java.util.List;

/* Bubble Sort implementation
    Choose Bubble Sort if:
    You are working with small datasets or educational purposes.
    The dataset is nearly sorted, as Bubble Sort performs well in such cases.

    O(n^2) time complexity in the average and worst cases, but O(n) in the best case (when the array is already sorted).
*/

public class BubbleSort extends Sorting {

    protected void sortArray(int[] arr, int left, int right) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    protected void sortArray(List<Integer> list, int left, int right) {
        for (int i = left; i < right; i++) {
            for (int j = left; j < right - (i - left); j++) {
                if (list.get(j) > list.get(j + 1)) {
                    // swap list[j] and list[j+1]
                    int temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }
    
}
