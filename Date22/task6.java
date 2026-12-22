

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main5 {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        Pattern p = Pattern.compile("^[6-9][0-9]{9}$");
        Matcher m = p.matcher(str);
        if(m.matches()) {
        	System.out.println("valid");
        }
        else {
        	System.out.println("invalid");
        }

    }
}
