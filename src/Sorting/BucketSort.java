package Sorting;

import java.util.Arrays;

public class BucketSort {
    /*
    Problem: Sort Ages
    You are given an array `ages` of integers where each element represents the age of a person.
    Return the array sorted in non-decreasing order.
    You may assume all ages are in the range `0 <= age <= 120`.
    we want a sort with O(n) complexity
    */
    public int[] sortAges(int[] ages) {
        // TODO: implement counting sort here
        int[] res =  new int[ages.length];
        int[] frequencies = new int[121];
        for (int age : ages) {
            frequencies[age]++;
        }

        int index = 0;
        for (int j = 0; j<frequencies.length; j++) {
            for (int i = 0; i < frequencies[j]; i++) {
                res[index++] = j;
            }
        }

        return res;
    }

    public static void main(String[] args) {
        BucketSort sol = new BucketSort();

        int[] test1 = {10, 25, 20, 10, 30, 25};
        System.out.println("Test1: " + Arrays.toString(sol.sortAges(test1)));

        int[] test2 = {5, 3, 5, 2, 1};
        System.out.println("Test2: " + Arrays.toString(sol.sortAges(test2)));

        int[] test3 = {0, 0, 0, 0};
        System.out.println("Test3: " + Arrays.toString(sol.sortAges(test3)));

        int[] test4 = {120, 119, 118, 117};
        System.out.println("Test4: " + Arrays.toString(sol.sortAges(test4)));

        int[] test5 = {42};
        System.out.println("Test5: " + Arrays.toString(sol.sortAges(test5)));
    }
}

