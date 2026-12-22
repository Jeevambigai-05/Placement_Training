import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc= new Scanner(System.in);
	    int t = sc.nextInt();
		 while (t-- > 0) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();

            int sum = A + B;

            if (sum == C) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
