package CodingSession.Day5.Array;

public class DuplicatesUsingTraditionalFor {

    public static void findDuplicates(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(" "+arr[i]);
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] numArr = {2,9,5,7,2,6,9,3,3,4,5};
        findDuplicates(numArr);
    }
}
