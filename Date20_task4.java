package tasks_20_12_2026;


import java.util.Scanner;

public class Main3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();

        int arr[][] = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < m; i++) {

            int sum = 0;
            int product = 1;

            for (int j = 0; j < n; j++) {

                sum = sum + arr[i][j];

                product = product * arr[i][j];

            }

            System.out.println("Sum of row " + (i + 1) + " = " + sum);
            System.out.println("Product of row " + (i + 1) + " = " + product);
        }

        sc.close();
    }
}
