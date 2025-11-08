import java.util.*;
import java.io.*;
import java.time.*;
import java.lang.*;

public class BubbleSort {
    public static void main(String[] args) {
        System.out.println("Hi, Javed!");
        Scanner sc = new Scanner(System.in);
        System.out.println("This program is developed by Engr. Muhammad Javed");

        int[] arr = {5, 1, 4, 2, 8};

        System.out.println("\nOriginal Array:");
        for (int num : arr)
            System.out.print(num + " ");

        // Bubble Sort Logic
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("\n\nSorted Array (Ascending Order):");
        for (int num : arr)
            System.out.print(num + " ");

        System.out.println("\n\nProgram executed successfully!");
    }
}
