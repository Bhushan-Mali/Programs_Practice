package DSA.basic_problems;

public class MultiplicationTable {

    // printing a multiplication table involves using a loop to calculate and print the product of a given number and the numbers in range from 1 to 10
    public static void PrintMultiplicationTable(int number){
        for (int i=1; i<=10; i++){
            System.out.println(number+" * "+i+" = "+ number*i);
        }
    }


    public static void main(String[] args) {
        MultiplicationTable.PrintMultiplicationTable(5);
    }
}
