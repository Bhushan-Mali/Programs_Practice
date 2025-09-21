package Logical_Programs;

// Problem statement: Write java program that find Duplicate values from array
// Algorithm:
/*        1. create array of numbers
        2. duplicate elements can be found using two loops. The outer loop will iterate through the array from 0 to
           length of the array. The outer loop select an element. The inner loop will be used to compare the selected
           element with the rest of elements of array.
        3. if match is found which means the duplicate element is found then display the elements.
*/

public class DuplicateFromArray {

    public void findDuplicateFromArray(int[] numArray){
        for (int i=0; i<numArray.length; i++) {
            for (int j=i+1; j<numArray.length; j++){
                if (numArray[i] == numArray[j]){
                    System.out.println(numArray[i]);
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] numArray = {1,2,3,40,5,6,7,8,3,80,9,100,11,6,12,13,40,2};
        DuplicateFromArray obj = new DuplicateFromArray();
        obj.findDuplicateFromArray(numArray);
    }
}
