package Sorting.InsertionSort.Day3;

import java.util.Arrays;

public class alphabeticallySorting {

    public static void main(String[] args) {

        String[] arr = {"Rahul", "Aman", "Sachin", "Karan", "Vikas"};

        for (int i = 1; i < arr.length; i++) {

            String key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].compareTo(key) > 0) {

                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        System.out.println(Arrays.toString(arr));
    }
}
