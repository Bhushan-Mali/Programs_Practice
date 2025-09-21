package Logical_Programs;

public class PalindromeString {

    public static void main(String[] args) {

        String string = "madam";

        StringBuilder sb = new StringBuilder(string);
        String reversedString = String.valueOf(sb.reverse());
        if (string.equals(reversedString)){
            System.out.println(sb.reverse());
        } else {
            System.out.println("Not a palindrome string");
        }
    }
}
