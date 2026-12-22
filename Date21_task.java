
import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        System.out.println("\n--- BASIC METHODS ---");

        System.out.println("Length: " + s.length());
        System.out.println("Uppercase: " + s.toUpperCase());
        System.out.println("Lowercase: " + s.toLowerCase());
        System.out.println("Trim: " + s.trim());
        System.out.println("Is Empty: " + s.isEmpty());
        System.out.println("Is Blank: " + s.isBlank());

        System.out.println("\n--- CHARACTER METHODS ---");

        System.out.println("First Character: " + s.charAt(0));
        System.out.println("Last Character: " + s.charAt(s.length() - 1));
        System.out.println("Index of a: " + s.indexOf('a'));
        System.out.println("Last Index of a: " + s.lastIndexOf('a'));

        System.out.println("\n--- SUBSTRING METHODS ---");

        System.out.println("Substring: " + s.substring(1));
        System.out.println("Substring: " + s.substring(1, 4));

        System.out.println("\n--- COMPARISON METHODS ---");

        System.out.println("Equals: " + s.equals(s2));
        System.out.println("Equals Ignore Case: " + s.equalsIgnoreCase(s2));
        System.out.println("Compare To: " + s.compareTo(s2));
        System.out.println("Starts With: " + s.startsWith("Java"));
        System.out.println("Ends With: " + s.endsWith("Java"));
        System.out.println("Contains: " + s.contains("Java"));

        System.out.println("\n--- REPLACE METHODS ---");

        System.out.println("Replace Character: " + s.replace('a', '@'));
        System.out.println("Replace String: " + s.replace("Java", "Python"));
        System.out.println("Replace First: " + s.replaceFirst("a", "@"));
        System.out.println("Replace All: " + s.replaceAll("a", "@"));

        System.out.println("\n--- OTHER METHODS ---");

        System.out.println("Concat: " + s.concat(s2));
        System.out.println("Repeat: " + s.repeat(2));
        System.out.println("To Char Array: " + Arrays.toString(s.toCharArray()));
        System.out.println("Split: " + Arrays.toString(s.split(" ")));
        System.out.println("Join: " + String.join("-", s, s2));
        System.out.println("Reverse: " + new StringBuilder(s).reverse());
        System.out.println("Value Of: " + String.valueOf(123));
        System.out.println("Formatted: " + String.format("String: %s", s));

    }
}
