package com.sortingengine.sortingengine.src.main.java.service;

import java.util.List;

/* Heap Sort implementation
    Choose Heap Sort if:
        You need a guaranteed O(n log n) time complexity in all cases.
        You are working with large datasets and memory is a concern.

    O(n log n) time complexity in all cases (best, average, worst).
*/

public class HeapSort extends Sorting {

    protected void sortArray(List<Integer> list, int left, int right) {
        int[] arr = list.stream().mapToInt(Integer::intValue).toArray();
        sortArray(arr, left, right);
        for (int i = 0; i < arr.length; i++) {
            list.set(i, arr[i]);
        }
    }

    protected void sortArray(int[] arr, int left, int right) {
        // Build heap (rearrange array)
        for (int i = right / 2 - 1; i >= left; i--) {
            heapify(arr, right, i);
        }

        // One by one extract an element from heap
        for (int i = right; i > left; i--) {
            // Move current root to end
            int temp = arr[left];
            arr[left] = arr[i];
            arr[i] = temp;

            // call max heapify on the reduced heap
            heapify(arr, i - 1, left);
        }
    }

    private void heapify(int[] arr, int n, int i) {
        int largest = i; // Initialize largest as root
        int leftChild = 2 * i + 1; // left = 2*i + 1
        int rightChild = 2 * i + 2; // right = 2*i + 2

        // If left child is larger than root
        if (leftChild <= n && arr[leftChild] > arr[largest]) {
            largest = leftChild;
        }

        // If right child is larger than largest so far
        if (rightChild <= n && arr[rightChild] > arr[largest]) {
            largest = rightChild;
        }

        // If largest is not root
        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            // Recursively heapify the affected sub-tree
            heapify(arr, n, largest);
        }
    }
    
}
