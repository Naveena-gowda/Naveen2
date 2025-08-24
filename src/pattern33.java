public class pattern33 {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n - 1; i++) {

            int count = i;
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(count++ + " ");

            }
            System.out.println(" ");
            if (i == (n - 1)) {
                break;
            }

            int k = 1;
            do {
                System.out.print(" ");
                k++;
            }
            while (k <= i);

        }
        for (int i = n - 2; i >= 1; i--) {
            for (int k = 1; k < i; k++) {
                System.out.print(" ");
            }
            int count = i;
            for (int j = 1; j <= n - i; j++) {
                System.out.print(count++ + " ");
            }
            System.out.println(" ");


        }

    }
}

