
import java.util.*;

class Codechef {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            String s = sc.next();

            for (int i = 0; i < n; i += 2) {

                String pair = s.substring(i, i + 2);

                if (pair.equals("00")) {
                    System.out.print("A");
                }
                else if (pair.equals("01")) {
                    System.out.print("T");
                }
                else if (pair.equals("10")) {
                    System.out.print("C");
                }
                else {
                    System.out.print("G");
                }
            }

            System.out.println();
        }
    }
}
