package tasks_20_12_2026;
import java.util.*;

public class Main2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[][] = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int det = arr[0][0] * arr[1][1]
                - arr[0][1] * arr[1][0];

        if (det == 0) {
            System.out.println("Inverse does not exist");
        }
        else {

            double inverse[][] = new double[2][2];

            inverse[0][0] = (double) arr[1][1] / det;
            inverse[0][1] = (double) -arr[0][1] / det;
            inverse[1][0] = (double) -arr[1][0] / det;
            inverse[1][1] = (double) arr[0][0] / det;

            System.out.println("Inverse matrix:");

            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print(inverse[i][j] + " ");
                }
                System.out.println();
            }
        }

        sc.close();
    }
}

}
