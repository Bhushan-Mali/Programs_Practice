package DSA.basic_problems.Fibonacci;

//Problem statement: calculate fibonacci series using Recursion
public class Fibonacci_using_Recursion {

    static int count = 2;

    public static void fibonacci(int num1, int num2) {
        if (count < 10) {
            int fibonacci_number = num1 + num2;
            System.out.println(fibonacci_number);
            num1 = num2;
            num2 = fibonacci_number;
            count += 1;     // count = count + 1
            fibonacci(num1, num2);  // function calling itself
        } else {
            return;
        }
    }

    public static void main(String[] args) {
        System.out.println(0);
        System.out.println(1);
        fibonacci(0, 1);
    }
}
