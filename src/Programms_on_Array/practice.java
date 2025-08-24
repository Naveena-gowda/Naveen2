package Programms_on_Array;

import java.util.Scanner;

public class practice {


    static void linearSearch ( int[] a)
    {
        for(int i=1; i<a.length;i++){
            int key=a[i];
            int j=i-1;
            while(j>=0 && a[j]>key){
                a[j+1]=a[j];
                j--;
            }
            a[j+1]=key;


        }



    }
    public static void main(String[] args) {



        System.out.println("Enter a size of an array");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        System.out.println("Enter a values");
        int a[] = new int[n];
        for (int i = 0; i < a.length; i++) {
            a[i] = scan.nextInt();
        }

        linearSearch(a);
        for (int i=1; i<a.length; i++){
            System.out.print(a[i]);
        }


    }
}
