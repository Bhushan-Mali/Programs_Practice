package DSA.basic_problems.Fibonacci;

//Problem statement: calculate fibonacci series using for loop
public class Fibonacci_Using_For_Loop {

    public static void main(String[] args) {

        int num1 = 0, num2 = 1;

        System.out.println(num1);
        System.out.println(num2);

        for (int i = 0; i < 10; i++) {
            int fibonacci_number = num1 + num2;
            System.out.println(fibonacci_number);
            num1 = num2;
            num2 = fibonacci_number;
        }
    }
}
