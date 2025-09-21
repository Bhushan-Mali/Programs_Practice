package CodingSession.Day4;

public class BubbleSort {

    /*public static void doSorting(int[] arr){

    }*/

    public static void main(String[] args) {

        int[] arr = {2,11,5,9,7};
        int temp = 0;
        //first we will start the loop from zero
        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr.length - 1; j++) {
                //checks if i value is greater than j value or not ?
                if (arr[j] > arr[j+1]) {
                    //do swapping
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        System.out.println("After Bubble Sort");
        for (int value : arr){
            System.out.print(value+" ");
        }
    }
}
