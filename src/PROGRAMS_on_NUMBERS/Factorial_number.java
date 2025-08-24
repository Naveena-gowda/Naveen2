package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

public class Factorial_number {
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();

        int fact=1;
        for (int i=1;i<=n;i++){
            fact=fact*i;
        }
        System.out.println("Factorial of given number : " + fact );
    }
}
