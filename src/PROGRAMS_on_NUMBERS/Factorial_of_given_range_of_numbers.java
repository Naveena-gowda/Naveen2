package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

public class Factorial_of_given_range_of_numbers {


    static int fact(int i) {

        int fact = 1;
        for (int j = i; j >= 1; j--) {
            fact = fact * j;
        }
        return fact;


    }


    //use while method to get factorial of each number

    static int fact1(int i) {

        int fact = 1;
        while (i > 0) {
            fact = fact * i;
            i--;
        }
        return fact;

    }

    public static void main(String[] args) {
        System.out.println("enter a number you want to find a range of factorial");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        System.out.println("entered number range of factorial");
        for (int i = 0; i <= n; i++) {

            System.out.println(i+"! -  " + fact(i));
            System.out.println(i+"! -  " + fact1(i));
        }


    }
}
