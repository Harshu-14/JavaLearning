package day17_25072025;

public class MethodOverLoadingDemo {
	
	public void display(String b, int a)
	{
		System.out.println("Method 1");
	}
	
	public void display(int a, String b)
	{
		System.out.println("Method 2");
	}

	public static void main(String[] args) {
		MethodOverLoadingDemo mo=new MethodOverLoadingDemo();
        mo.display(10, "Harsha");  // Method 2 will be called
        mo.display("Harshitha", 100);    // Method 1 will be called
	}

}
