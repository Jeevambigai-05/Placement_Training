
import java.util.*;
public class Main1 {
	public static void main(String [] args) {
		 Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();

	        int arr[] = new int[n];

	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        int larg = Integer.MIN_VALUE;
	        int sec_larg = Integer.MIN_VALUE;

	        int small = Integer.MAX_VALUE;
	        int sec_small = Integer.MAX_VALUE;

	        for (int i = 0; i < n; i++) {

	            if (arr[i] > larg) {
	                sec_larg = larg;
	                larg = arr[i];
	            }
	            else if (arr[i] > sec_larg && arr[i] != larg) {
	                sec_larg = arr[i];
	            }

	            if (arr[i] < small) {
	                sec_small = small;
	                small = arr[i];
	            }
	            else if (arr[i] < sec_small && arr[i] != small) {
	                sec_small = arr[i];
	            }
	        }

	        System.out.println("Second largest: " + sec_larg);
	        System.out.println("Second smallest: " + sec_small);

	     
	    }
	}
