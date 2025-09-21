package Functional_Interface;

public class Main implements Example1{

	@Override
	public void say(String msg) {
		// TODO Auto-generated method stub
		System.out.println(msg);
	}
	
	public static void main(String[] args) {
		
		Main obj = new Main();
		obj.say("Hi, Good Morning Everyone !");
		//System.out.println("Addition of a & b = "+Example1.add(10, 5));
		Example1.add(30, 20);
	}


}
