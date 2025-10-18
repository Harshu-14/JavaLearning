package Assignment4;

public class ParameterizedConstructor {
	
	public ParameterizedConstructor(int a, String b)
	{
	    System.out.println("My Age is: "+a);
	    System.out.println("My Name is: "+b);
	}
	

	public static void main(String[] args) {
		ParameterizedConstructor pc = new ParameterizedConstructor(26, "Harshitha");
		ParameterizedConstructor pc1 = new ParameterizedConstructor(25, "Gagana");
	}

}
