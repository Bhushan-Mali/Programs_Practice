package CodingSession.Day4;

public class LinearSearch {

    public static int findIndexOfElement(int[] arr, int target){
        int length = arr.length;
        for (int i = 0; i < length; i++) {
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }


    public static void main(String[] args) {

        int[] arr = {10, 25, 40, 35, 50};
        int result = findIndexOfElement(arr, 50);
        if (result == -1) {
            System.out.println("Element not found so returning " + result);
        } else {
            System.out.println("Element found at index " + result);
        }
    }
}
