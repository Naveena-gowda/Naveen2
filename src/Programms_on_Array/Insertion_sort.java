package Programms_on_Array;

import java.util.Scanner;

public class Insertion_sort {


    static void insertion_Sort(int[] a) {

        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            for (; j >= 0 && a[j] > key; j--) {
                a[j + 1] = a[j];
            }
            a[j + 1] = key;

        }


    }

    public static void main(String[] args) {

        System.out.println("Enter a size");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] a = new int[n];

        System.out.println("Enter a values ");
        for (int i =0; i < n; i++) {
            a[i] = scan.nextInt();
        }

        insertion_Sort(a);
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
    }
}
