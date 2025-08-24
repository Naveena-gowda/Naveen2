package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

public class Check_given_no_isprime {

    public static void main(String[] args) {
        System.out.println("Enter a number you want");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        boolean isprime = true;
        if (n <= 1) {
            isprime = false;
        } else {
            for (int i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    isprime = false;
                    break;
                }
            }
        }
        if (isprime ==true) {
            System.out.println(n + " is  a prime number");
        } else {
            System.out.println(n + " is not a prime number");

        }

    }


}
