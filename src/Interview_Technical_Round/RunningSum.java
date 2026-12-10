package Interview_Technical_Round;

public class RunningSum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        // Calculate running sum in-place
        for (int i = 1; i < arr.length; i++) {
            arr[i] = arr[i] + arr[i - 1];
        }

        // Print the output: 1 3 6 10 15
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
