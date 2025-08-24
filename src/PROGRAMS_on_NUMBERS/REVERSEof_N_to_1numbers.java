package PROGRAMS_on_NUMBERS;

import java.util.Scanner;

public class REVERSEof_N_to_1numbers {
    public static void main(String[] args) {
        System.out.println("Enter the number you want to reverse it to till 1");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = n; i >= 1; i--) {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println(" ignore it ");
            }


        }
    }
}

