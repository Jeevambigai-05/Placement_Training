
import java.util.regex.*;
import java.util.*;

public class Main {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
String str=sc.nextLine();
Pattern p=Pattern.compile("[0-9]+");
Matcher m= p.matcher(str);
if(m.matches()) {
	System.out.println("True");
}
else {
	System.out.println("False");
}


}
}
