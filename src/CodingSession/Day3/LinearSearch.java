package CodingSession.Day3;

public class LinearSearch {

    public static int linearSearch(int[] array, int target){
        for (int i = 0; i < array.length; i++){
            if(array[i] == target){
                return i;
            }
        }
        return -1;
    }


    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        int result = linearSearch(arr, 40);
        if(result == -1){
            System.out.println("Element not found so returning "+result);
        } else {
            System.out.println("Element found at index: "+result);
        }
    }
}
