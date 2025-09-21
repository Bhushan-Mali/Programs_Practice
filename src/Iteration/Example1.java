package Iteration;

public class Example1 {

	public static void main(String[] args) {
		
		for(int i = 0; i<5; i++)
		{
			System.out.println("Hello");
			i++;
			i--;
		}
	}
}

/*
 * i++ will increment the value of i by 1 but in next statement i-- will
 * decrement the value of i by 1 Hence these two operations are not making any
 * sense.
 */