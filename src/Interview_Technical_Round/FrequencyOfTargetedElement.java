package Interview_Technical_Round;

public class FrequencyOfTargetedElement {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 3, 4, 2};

        int target = 2;
        int count = 0;

        for (int num: arr) {
            if (num == target) {
                count++;
            }
        }

        System.out.println("Frequency of targeted element '" + target + "' is " + count);
    }
}
