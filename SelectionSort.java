import java.util.*;
import java.io.*;
import java.time.*;
import java.lang.*;

public class SelectionSort {
    public static void main(String[] args) {
        System.out.println("Hi, Javed!");
        Scanner sc = new Scanner(System.in);
        System.out.println("This program is developed by Engr. Muhammad Javed");

        int[] arr = {64, 25, 12, 22, 11};

        System.out.println("\nOriginal Array:");
        for (int num : arr)
            System.out.print(num + " ");

        // Selection Sort Logic
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        System.out.println("\n\nSorted Array (Ascending Order):");
        for (int num : arr)
            System.out.print(num + " ");

        System.out.println("\n\nProgram executed successfully!");
    }
}
