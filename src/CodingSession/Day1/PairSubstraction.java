package CodingSession.Day1;

public class PairSubstraction {
    public static void main(String[] args) {

        int[] numbers = {2,5,4,3,9,1,2,5,8,6};
        int target = 3;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers.length; j++) {
                if (numbers[i] - numbers[j] == 3){
                    System.out.println("Pair: "+ "("+numbers[i]+", "+ numbers[j]+")");
                }
            }
        }

    }
}
