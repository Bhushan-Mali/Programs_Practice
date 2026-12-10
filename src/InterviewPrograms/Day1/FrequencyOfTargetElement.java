package InterviewPrograms.Day1;

// Frequency of Target element from array
public class FrequencyOfTargetElement {

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,4,3,2,3};
        int target = 3;
        int count = 0;

        for (int num: arr) {
            if (num == target) {
                count++;
            }
        }

        System.out.println("Frequency of targeted element is " + count);
    }
}
