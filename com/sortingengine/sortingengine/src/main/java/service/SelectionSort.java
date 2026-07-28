package com.sortingengine.sortingengine.src.main.java.service;

import java.util.List;

/* Selection Sort implementation
    Choose Selection Sort if:
        You have a small dataset.
        Memory is a concern and you want to minimize the number of swaps.

    O(n^2) time complexity in all cases (best, average, worst).
*/

public class SelectionSort extends Sorting {

    protected void sortArray(int[] arr, int left, int right) {
        for (int i = left; i < right; i++) {
            int minIndex = i;
            for (int j = i + 1; j <= right; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Swap the found minimum element with the first element
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    protected void sortArray(List<Integer> list, int left, int right) {
        for (int i = left; i < right; i++) {
            int minIndex = i;
            for (int j = i + 1; j <= right; j++) {
                if (list.get(j) < list.get(minIndex)) {
                    minIndex = j;
                }
            }
            // Swap the found minimum element with the first element
            int temp = list.get(minIndex);
            list.set(minIndex, list.get(i));
            list.set(i, temp);
        }
    }
    
}
