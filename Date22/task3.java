
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main2 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	String str= sc.nextLine();
	Pattern p=Pattern.compile("[0-9]");
	Matcher m=p.matcher(str);
	int count=0;
	while(m.find()) {
		count++;
		
	}
	System.out.println(count);
}
}
