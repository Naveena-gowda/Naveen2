package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

public class prime_number {
    public static void main(String[] args) {

        System.out.println("enter a number you want ");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        for (int i = 2; i <= n; i++) {
            boolean isprime = true;

            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    isprime = false;
                    break;
                }
            }
            if (isprime == true) {
                System.out.println(i);
            }

        }


    }
}


