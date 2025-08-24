public class Pattern25 {
    public static void main(String[] args) {
        int n = 5;
        char ch = 65;
        for (int i = 1; i <= n; i++) {

            if (i % 2 != 0) {

                for (int j = 1; j <= i; j++) {
                    System.out.print(ch++ + " ");
                }


            }

            else {



                char charrev = (char) ((ch + i) - 1);
                for (int j = 1; j <= i; j++) {


                    System.out.print(charrev-- + " ");
                    ch++;
                }



            }

            System.out.println("");
        }
    }
}




