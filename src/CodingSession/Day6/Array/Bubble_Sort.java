package CodingSession.Day6.Array;

public class Bubble_Sort {

    /*      def: its simple sorting algorithm which compares two adjacent values.
            if first value is greater than second value then do swapping.
            repeat this until the array gets sorted.                                 */

    public static void doBubbleSort(int[] arr) {
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr.length-1; j++) {
                if(arr[j] > arr[j+1]) {
                    //do swapping
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for(int num : arr) {
            System.out.print(num+" ");
        }
    }


    public static void main(String[] args) {
        int[] numArr = {5,2,7,3,6,4,1};
        doBubbleSort(numArr);
    }
}
