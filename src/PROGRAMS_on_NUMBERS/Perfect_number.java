package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

//Perfect number, a	positive integer that	is	equal	to	the	sum	of	its	proper divisors.	The	smallest	perfect	number	is	6,	which	is	the	sum	of	1,	2,	and	3.
public class Perfect_number {
    public static void main(String[] args) {

        System.out.println("enter a number you want");
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int sum=0;
        for (int i = 1; i <= n/2; i++) {
            if(n%i==0){
                sum=sum+i;
                System.out.println(sum);
            }
        }
        if(sum==n){
            System.out.println("given number is perfect number");
        }
        else{
            System.out.println("given number is not a perect number");
        }


    }
}
