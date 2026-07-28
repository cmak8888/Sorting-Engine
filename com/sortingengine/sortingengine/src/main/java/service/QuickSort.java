package com.sortingengine.sortingengine.src.main.java.service;

import java.util.List;

    /* Quick Sort implementation
    Choose Quick Sort if:
        You are working with large datasets.
        You need a fast average-case performance.
        The dataset is randomly ordered.

    O(n log n) time complexity on average, but O(n^2) in the worst case.
*/

public class QuickSort extends Sorting {

    protected void sortArray(int[] arr, int left, int right) {
        if (left < right) {
            int pivotIndex = partition(arr, left, right);
            sortArray(arr, left, pivotIndex - 1);
            sortArray(arr, pivotIndex + 1, right);
        }
    }

    private int partition(int[] arr, int left, int right) {
        int pivot = arr[right];
        int i = left - 1;
        for (int j = left; j < right; j++) {
            if (arr[j] <= pivot) {
                i++;
                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // Swap arr[i + 1] and arr[right] (or pivot)
        int temp = arr[i + 1];
        arr[i + 1] = arr[right];
        arr[right] = temp;
        return i + 1;
    }

    protected void sortArray(List<Integer> list, int left, int right) {
        // QuickSort is not typically implemented for List<Integer> in this way,
        // but you can implement a similar logic if needed.
    }
    
}
