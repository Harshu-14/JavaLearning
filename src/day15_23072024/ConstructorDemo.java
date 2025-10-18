package day15_23072024;

public class ConstructorDemo {
	
	public ConstructorDemo()
	{
		System.out.println("It is a Constructor");
	}
	
	public ConstructorDemo(int a, String b, boolean bl)
	{
	    System.out.println("My Age is: "+a+"---> "+b+" ---> "+bl);
	}
	
	public static void main(String[] args) {
		ConstructorDemo cd= new ConstructorDemo(); // whenever the object is created the constructor will be called automatically 
        ConstructorDemo cd1 = new ConstructorDemo(25, "Harshitha", true); // Parameterized Constructor
	}

}
