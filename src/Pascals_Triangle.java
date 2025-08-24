public class Pascals_Triangle {
    public static void main(String[] args) {
        int n = 10;

        for (int i = 1; i <= n; i++) {
            for (int k = 1; k <= n - i; k++) {
                System.out.print(" ");
            }
            int x=1;
            for (int j = 1; j <= i ; j++) {


                System.out.printf("%3d", x);
                x=x*(i-j)/j;

            }
            System.out.println("");
        }
    }
}
