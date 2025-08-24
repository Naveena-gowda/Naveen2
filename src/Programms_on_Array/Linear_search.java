package Programms_on_Array;

import java.util.Scanner;

public class Linear_search {

    static int LinearSearch(int[] a, int k) {
        int i = 0;

        while(i<a.length && a[i]!=k){
            i++;
        }
        return (i<a.length? i: -1);



      /*  while (i < a.length) {
            if (a[i] == k) {
                return i;
            }
            i++;
        }

        return -1;
*/

    }


    public static void main(String[] args) {

        System.out.println("Enter a array size");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        System.out.println("Enter a values");
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }
        System.out.println("Enter a value you want to search");
        int k = scan.nextInt();

        System.out.println(LinearSearch(a, k));


    }
}
