package DSA.basic_problems;

public class EvenOrOdd {

    // function which checks the number entered by user is even or odd
    public static void checkEvenOrOdd(int number){
        if (number % 2 == 0){
            System.out.println("Number is even!");
        } else {
            System.out.println("Number is odd!");
        }
    }

    public static void main(String[] args) {
        EvenOrOdd.checkEvenOrOdd(11);
    }
}
