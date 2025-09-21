package constructor;

public class Example1 {
	
	//constructor with no parameter
	Example1(){
		System.out.println("Hello Mr.Aakash");
	}
	
	//constructor with single parameter
	Example1(int number){
		System.out.println("Number = "+number);
	}

	
	public static String name() {
		return "Mr.Ganesh";
	}

	
	public static void main(String[] args) {
		
		Example1 obj=new Example1();				// only constructor has called
		
		Example1 obj2=new Example1(100);			// called parameterized constructor which accept single integer value
				
		System.out.println(Example1.name());		// static method called by className
	
		System.out.println("Hello Mr.Bhushan");
	}
}
