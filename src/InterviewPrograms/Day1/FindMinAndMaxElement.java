package InterviewPrograms.Day1;

public class FindMinAndMaxElement {

    public static void main(String[] args) {

        int[] arr = {5,10,2,3,4,5,4,3,2,3};
        int min = arr[0];
        int max = arr[0];

        for (int num: arr) {
            if (num < min) {
                min = num;
            } else if (num > max) {
                max = num;
            }
        }
        System.out.println("Min element from array is " + min);
        System.out.println("Max element from array is " + max);
    }
}
