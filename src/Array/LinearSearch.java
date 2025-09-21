package Array;

public class LinearSearch {

    public static int findLinearSearchNumber(int target){

        int[] numbers = {1, 2, 3, 4, 5};

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int result = findLinearSearchNumber(14);
        System.out.println(result);
    }
}

// Linear search is a simple searching algorithm used to find the position of a target element in a list or array. It works by checking each element one by one,
// starting from the first element to the last, until the target element is found or the end of the list is reached.

// Steps:

// Start from the first element (index 0).
// Compare each element with the target element.
// If a match is found, return the index of the element.
// If the end of the list is reached without finding the element, return -1 (or a suitable "not found" indicator).