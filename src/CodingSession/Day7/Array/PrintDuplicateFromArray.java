package CodingSession.Day7.Array;

public class PrintDuplicateFromArray {

    public static void returnDuplicates(int[] arr) {
        for(int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i] == arr[j]) {
                    System.out.print(arr[i]+" ");
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] numArr = {5,3,5,6,8,3,7};
        returnDuplicates(numArr);
    }
}
