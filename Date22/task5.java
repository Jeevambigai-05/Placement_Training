

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main4 {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        Pattern p = Pattern.compile("^[a-zA-Z0-9]+@[a-z]+\\.[a-z]{2,}$");
        Matcher m = p.matcher(str);
        if(m.matches()) {
        	System.out.println("valid");
        }
        else {
        	System.out.println("invalid");
        }

    }
}

