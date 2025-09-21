package Interview_Technical_Round;

public class Exception_Que {

    public static void main(String[] args) {

        try {
            int num = 10;
            int result = num / 0;
            System.out.println("Result: " + result);

        } catch (Exception e) {
            System.out.println("Caught general Exception: " + e.getMessage());

        }
//        catch (ArithmeticException e) {     // Exception 'java.lang.ArithmeticException' has already been caught          (at line no. 12)
//            System.out.println("Caught ArithmeticException: " + e.getMessage());
//        }
    }
}
