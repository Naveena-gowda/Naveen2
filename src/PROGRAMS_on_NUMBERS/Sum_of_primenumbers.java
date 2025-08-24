package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

public class Sum_of_primenumbers {

    public static void main(String[] args) {

        System.out.println("Enter a number");
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int sum=0;
        if(n<=1){
            System.out.println("its not a prime number");
        }
        else{
            for(int i=2;i<=n; i++){
                boolean isprime=true;
                for(int j=2;j<=i/2;j++){
                    if(i%j==0){
                        isprime=false;
                        break;

                    }
                }
                if(isprime){
                   sum=sum+i;
                    System.out.println(sum);
                }


            }
            System.out.println("sum of given number" + sum);


        }


    }
}
