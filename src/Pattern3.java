public class Pattern3 {
    public static void main(String[] args) {


        int n = 5;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if ((i + 1) * (j + 1) < 10) {
                    System.out.print("0");
                }

                System.out.print((i + 1) * (j + 1)+ " ");
            }
            System.out.println(" ");
        }

    }
}

