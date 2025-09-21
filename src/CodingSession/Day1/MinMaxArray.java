package CodingSession.Day1;

public class MinMaxArray {
    public static void main(String[] args) {

        int[] numbers = {2,5,4,3,9,1,2};
        int min = numbers[0];
        int max = numbers[0];
        for (int number : numbers) {
            if (number < min) {
                min = number;
            }
            if (number > max) {
                max = number;
            }
        }
        System.out.println("Min number from array is: "+min);
        System.out.println("Max number from array is: "+max);
    }
}
