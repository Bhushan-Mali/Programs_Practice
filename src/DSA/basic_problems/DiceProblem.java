package DSA.basic_problems;
/*

You are given a cubic dice with 6 faces. All the individual faces have a number printed on them. The numbers are in the range of 1 to 6,
like any ordinary dice. You will be provided with a face of this cube, your task is to guess the number on the opposite face of the cube.

Examples:

Input: n = 2
Output: 5
Explanation: For dice facing number 5 opposite face will have the number 2.


Input: 6 = 6
Output: 1

Hint: the sum of two opposite sides of a cubical dice is equal to 7.

*/

public class DiceProblem {

    /* Approach 1 */
    public static int guessTheNumber(int faceValue){
        if (faceValue == 6) {
            return 1;
        } else if (faceValue == 5) {
            return 2;
        } else if(faceValue == 4) {
            return 3;
        } else if (faceValue == 3) {
            return  4;
        } else if (faceValue == 2) {
            return 5;
        } else if (faceValue == 1) {
            return 6;
        }
        return -1;
    }

    /* Approach 2 */
    public static int guessTheNumber1(int number){
        int difference = 7 - number;
        if(difference >= 1){
            return difference;
        }
        return -1;
    }

    public static void main(String[] args) {
        int result = guessTheNumber(6);
        System.out.println(result);

        int resultNew = guessTheNumber1(3);
        System.out.println(resultNew);
    }
}
