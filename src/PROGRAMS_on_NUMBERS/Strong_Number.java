package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

// Def: Strong	numbers are	the numbers whose	sum	of	factorial	of	digits	is	equal	to	the	original number.Example:	145	is	a strong	number
public class Strong_Number {

    static int fact(int digit) {
        int fact = 1;
        for (int i = 1; i <= digit; i++) {
            fact = fact * i;

        }
        return fact;
    }

    static void getdigit(int i) {
        int original = i;
        int reverse = 0;
        while (i != 0) {
            int digit = i % 10;
            reverse = reverse + fact(digit);
            i = i / 10;

        }
        if (reverse == original) {
            System.out.println(reverse + " is a strong number");
        }

    }

    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        if (n == 0) {
            System.out.println("number is not a strong number");

        } else

            for (int i = 1; i <= n; i++) {

                getdigit(i);
            }

    }


}

