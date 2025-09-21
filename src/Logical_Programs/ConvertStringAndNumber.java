package Logical_Programs;

public class ConvertStringAndNumber {
    public static void main(String[] args) {

        //convert int to string
        int number = 100;
        System.out.println(String.valueOf(number));

        Integer intValue = 123;
        String strValue = intValue.toString(); // "123"
        System.out.println(strValue);


        //convert string to int
        String number1 = "200";
        System.out.println(String.valueOf(number1));

        String str = "Hello, World!";
        String sameStr = str.toString(); // "Hello, World!"
        System.out.println(sameStr);

//        Key Differences
//        Functionality:
//
//        Integer.toString(): Converts an Integer (or int) to its string representation.
//        String.toString(): Returns the string itself.
//        Return Value:
//
//        Integer.toString(): Produces a new String object representing the integer’s value.
//        String.toString(): Returns the same String object (itself).
    }
}
