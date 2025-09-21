package constructor;

public class ConstructorOverloading {

	int value1;
	int value2;
	
	ConstructorOverloading(){
		value1 = 10;
		value2 = 20;
		System.out.println("Inside first constructor");
	}
	
	ConstructorOverloading(int a){
		value1=a;
		System.out.println("Inside second constructor");
	}
	
	ConstructorOverloading(int a, int b){
		value1 = a;
		value2 = b;
		System.out.println("Inside third constructor");
	}
	
	public void display() {
		System.out.println("Value1 = "+value1);
		System.out.println("Value2 = "+value2);
	}
	
	public static void main(String[] args) {
		ConstructorOverloading obj  = new ConstructorOverloading();
		obj.display();
		
		ConstructorOverloading obj1 = new ConstructorOverloading(50);
		obj1.display();
		
		ConstructorOverloading obj2 = new ConstructorOverloading(50, 100);
		obj2.display();
	}
}
