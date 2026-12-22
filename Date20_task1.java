
import java.util.*;

public class Main {
	public static void main(String [] args) {
	Scanner sc = new Scanner(System.in);
	int n= sc.nextInt();
	int arr[]=new int[n];
	for(int i=0;i<n;i++) {
		arr[i]=sc.nextInt();	}
	int large = Integer.MIN_VALUE;
    int small = Integer.MAX_VALUE;
	 for(int i=0;i<n;i++) {
		 if(arr[i]> large)
			 large=arr[i];
		 else
			 small=arr[i];
	 }
	 System.out.println(large);
	 System.out.println(small);
	 
}
}
