package com.sortingengine.sortingengine.src.main.java.service;

import java.util.List;

/* Insertion Sort implementation
    Choose Insertion Sort if:
        You are working with small datasets.
        The dataset is nearly sorted, as Insertion Sort performs well in such cases.
        You need a simple implementation with low overhead.

    O(n^2) time complexity in the average and worst cases, but O(n) in the best case (when the array is already sorted).
*/

public class InsertionSort extends Sorting {

    protected void sortArray(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;

            // Move elements of arr[left..i-1], that are greater than key,
            // to one position ahead of their current position
            while (j >= left && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    protected void sortArray(List<Integer> list, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = list.get(i);
            int j = i - 1;

            // Move elements of list[left..i-1], that are greater than key,
            // to one position ahead of their current position
            while (j >= left && list.get(j) > key) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }
    
}
