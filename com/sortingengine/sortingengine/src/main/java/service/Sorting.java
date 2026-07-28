package com.sortingengine.sortingengine.src.main.java.service;
import java.util.List;

public abstract class Sorting {

    public void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        sortArray(arr, 0, arr.length - 1);
    }

    protected abstract void sortArray(int[] arr, int left, int right);
    protected abstract void sortArray(List<Integer> list, int left, int right);

}
