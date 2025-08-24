public class Pattern17 {

    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n; i++) {

            for (int k = 1; k <= (n - i); k++) {
                System.out.print("  ");
            }
            int count = 1;
            for (int j = 1; j <= (2 * i) - 1; j++) {

                if (i > j) {

                    System.out.print(count++ + " ");
                } else {
                    System.out.print(count-- + " ");
                }
            }
            System.out.println("");
        }


    }

}



