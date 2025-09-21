package DSA.basic_problems;

// Sum of first n natural numbers
public class SumOfFirstNaturalNumber {

    public static void sumOfFirstNaturalNumber(int number){
        int sum = 0;    //first we will declare temp variable to store sum
        for(int i = 0; i <= number; i++){
            sum = sum + i;  // sum = 1,3,6,10,15 ... = 55
        }
        System.out.println("Sum of first n natural numbers is: "+sum);
    }

    public static void main(String[] args) {
        SumOfFirstNaturalNumber.sumOfFirstNaturalNumber(10);
    }
}
