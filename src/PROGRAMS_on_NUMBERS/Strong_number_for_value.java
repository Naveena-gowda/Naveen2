package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

public class Strong_number_for_value {

    static int fact(int i) {

        int fact = 1;
        while (i >0) {
            fact = fact * i;
            i--;
        }
        return fact;
    }

    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int t = n;
        int final_value = 0;
        if (n == 0) {
            System.out.println("Given number is Zero -not a strong");
        } else {
            while (n != 0) {
                int digit = n % 10;
                final_value = final_value + fact(digit);
                n = n / 10;

            }
            if (final_value == t) {
                System.out.println("given number is strong");
            } else
                System.out.println("Number is not a strong number");

        }
    }
}
