package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

public class Print1_to_Nnumbers {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Enter the nth number");
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for (int i=1;i<=n;i++){
            System.out.println(i);
            Thread.sleep(2000);
        }

    }
}