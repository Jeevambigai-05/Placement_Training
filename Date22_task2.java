

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main1 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	String str=sc.nextLine();
	Pattern p=Pattern.compile("[a-zA-Z]+");
	Matcher m= p.matcher(str);
	if(m.matches()) {
		System.out.println("True");
	}
	else {
		System.out.println("False");
	}
}
}
