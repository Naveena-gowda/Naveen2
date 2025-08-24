public class Pattern2 {
    public static void main(String[] args) {

        int n = 5;
        int a = 0;
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {


                if (a < 9) {
                    System.out.print("0");
                }
                System.out.print(++a + " ");

            }
            System.out.println();
        }
    }
}

