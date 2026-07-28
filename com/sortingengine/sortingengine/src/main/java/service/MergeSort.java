package com.sortingengine.sortingengine.src.main.java.service;

import java.util.List;
import java.util.ArrayList;

/* Merge Sort implementation 
    Choose Merge Sort if:
        You need to process massive, complex datasets efficiently.
        Guaranteed, predictable performance timelines are strictly required.
        You are working with linked lists, as they can change pointers rather than duplicating raw memory blocks

    O(n log n) time complexity in all cases (best, average, worst).
*/

public class MergeSort extends Sorting {

    protected void sortArray(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            sortArray(arr, left, mid);
            sortArray(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    //review
    protected void sortArray(List<Integer> list, int left, int right) {
        int mid = left + (right - left) / 2;
        int n1 = mid - left + 1;
        int n2 = right - mid;

        List<Integer> L = new ArrayList<>();
        List<Integer> R = new ArrayList<>();

        for (int i = 0; i < n1; ++i)
            L.add(list.get(left + i));
        for (int j = 0; j < n2; ++j)
            R.add(list.get(mid + 1 + j));

        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (L.get(i) <= R.get(j)) {
                list.set(k, L.get(i));
                i++;
            } else {
                list.set(k, R.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            list.set(k, L.get(i));
            i++;
            k++;
        }

        while (j < n2) {
            list.set(k, R.get(j));
            j++;
            k++;
        }
    }
    
    private void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
}
