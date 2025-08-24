package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

//Perfect number, a	positive integer that	is	equal	to	the	sum	of	its	proper divisors.	The	smallest	perfect	number	is	6,	which	is	the	sum	of	1,	2,	and	3.
public class Range_of_Perfect_number {
    public static void main(String[] args) {

        System.out.println("enter a number ");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        // N/2 because with in half of its range only u will find whther its perfect or not
        for (int i = 1; i <= n; i++) {

            int sum = 1;
            for (int j = 2; j <= i/2 ; j++) {
                if (i % j == 0) {
                    sum = sum + j;

                }
            }
            if (sum == i) {
                System.out.println(i + "its perect number");
            }

        }


    }
}
