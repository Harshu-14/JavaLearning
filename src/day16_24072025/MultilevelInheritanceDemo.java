package day16_24072025;

// GrandFather class
class GrandFather {
	public void gf()
	{
		System.out.println("GrandFather Method");
	}
}

// Father class extends GrandFather
class Father extends GrandFather {
	public void f() 
	{
		System.out.println("Father Method");
	}
}

// Child class extends Father (Multilevel Inheritance)
public class MultilevelInheritanceDemo extends Father {

	public void me() 
	{
		System.out.println("My Method");
	}

	public static void main(String[] args) {
		MultilevelInheritanceDemo mil = new MultilevelInheritanceDemo();
		mil.gf(); // GrandFather method
		mil.f();  // Father method
		mil.me(); // Child method
	}
}
