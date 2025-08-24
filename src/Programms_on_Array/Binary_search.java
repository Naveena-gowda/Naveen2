package Programms_on_Array;

import javax.xml.transform.Source;
import java.util.Arrays;
import java.util.Scanner;

public class Binary_search {

    static int searchBinary(int[] a, int k) {
        int l = 0;
        int h = a.length - 1;
        int mid = 0;

        while (l <= h) {
            mid = (l + h) / 2;
            if (k == a[mid]) {
                return mid;
            } else if (k < a[mid]) {

                h = mid - 1;
                l = l;

            } else {

                h = h;
                l = mid + 1;
            }
        }
        return -1;

    }

    public static void main(String[] args) {
        System.out.println("Entera size of an array");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        System.out.println("Enter a values of an array");
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }
        System.out.println("Enter a number you want to find");
        int k = scan.nextInt();
        Arrays.sort(a);

        System.out.println(searchBinary(a, k));
    }
}
