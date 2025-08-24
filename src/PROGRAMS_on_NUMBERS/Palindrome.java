package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner scan=new Scanner(System.in);

        int n=scan.nextInt();
        int original=n;
        int reverse=0;


        while (n!=0){
            int digit=n%10;
            reverse =reverse*10+digit;
            n=n/10;

        }
        if(reverse==original)
        {
            System.out.println("given number is palindrome");
        }
        else
        {
            System.out.println("no is not a palindrome" );
        }



    }
}
