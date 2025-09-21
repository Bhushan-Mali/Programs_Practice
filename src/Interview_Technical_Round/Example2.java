package Interview_Technical_Round;

public class Example2 {
    public static void main(String[] args) {

        int x = 5;
        int y = 6;

        if (x++ == --y) {
//            System.out.println("x = "+x);
//            System.out.println("y = "+y);
            System.out.println("Coding Ninjas");
        } else {
            System.out.println("Ninjas");
        }
    }
}

/*
Step-by-Step Execution:

Step 1: Initialization
        int x = 5; → x is assigned the value 5
        int y = 6; → y is assigned the value 6

Step 2: Condition Evaluation (if (x++ == --y))
        x++ → Post-increment: x is used first and then incremented.
            Value of x++ (before increment) = 5
            After this line, x becomes 6
        --y → Pre-decrement: y is decremented first, then used.
            y becomes 5 (before comparison)

        Since the condition is true, the if block executes.
*/
