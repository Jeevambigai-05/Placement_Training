
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            int maxSum = Integer.MIN_VALUE;

            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {

                    if (a[i] != a[j]) {
                        int sum = a[i] + a[j];

                        if (sum > maxSum) {
                            maxSum = sum;
                        }
                    }
                }
            }

            System.out.println(maxSum);
        }
    }
}
