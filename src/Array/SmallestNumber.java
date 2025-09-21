package Array;

public class SmallestNumber {
    public static void main(String[] args) {

        //declare an array
        int[] numbers = {3, 5, 7, 2, 8, 10};
        int smallestNumber = numbers[0];

        for (int i=1; i<numbers.length; i++){
            if (numbers[i] < smallestNumber){
                smallestNumber = numbers[i];
            }
        }
        System.out.println("Smallest number from array is : " +smallestNumber);

    }
}
