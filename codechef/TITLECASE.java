import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();

        for (int j = 0; j < t; j++) {

            String str = sc.nextLine();

            String[] word = str.split(" ");

            for (int i = 0; i < word.length; i++) {

                if (word[i].equals(word[i].toUpperCase())) {
                    System.out.print(word[i] + " ");
                }
                else {
                    String result = word[i].substring(0, 1).toUpperCase()
                                  + word[i].substring(1).toLowerCase();

                    System.out.print(result + " ");
                }
            }

            System.out.println();
        }
    }
}

	
