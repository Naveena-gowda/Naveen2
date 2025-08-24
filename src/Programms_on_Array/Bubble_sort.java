package Programms_on_Array;

import java.util.Scanner;

public class Bubble_sort {

    static void bubbleSort(int[] b) {

        for (int i = 0; i < b.length - 1; i++) {

            //sorted with ascending order
            for (int j = 0; j < b.length - i - 1; j++) {
                if (b[j] > b[j + 1]) {
                    int temp = b[j];
                    b[j] = b[j + 1];
                    b[j + 1] = temp;
                }
            }

        }

/*
// array with descending order
        for (int i = 0; i < b.length - 1; i++) {

            //sorted with descending order
            for (int j = 0; j < b.length - i - 1; j++) {
                if (b[j] < b[j + 1]) {
                    int temp = b[j];
                    b[j] = b[j + 1];
                    b[j + 1] = temp;
                }
            }

        }*/
    }


    public static void main(String[] args) {

        System.out.println("Enter a size of an array");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] a = new int[n];
        System.out.println("Enter a elements/numbers");
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }

        bubbleSort(a);

        for (int j = 0; j < a.length; j++) {
            System.out.print(a[j]);
        }


    }
}

