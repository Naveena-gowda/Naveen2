public class Lettercutting {
    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {
            int ch = 65;
            //int wrap=65;
            for (int j = 1; j <= n; j++) {

                if (j <= n - i + 1) {
                    System.out.print((char) (ch+j-1));
                }

                else{

                    System.out.print((char)(ch+(j-(n-i+2))));
                }

            }
            System.out.println("");
        }
    }
}
