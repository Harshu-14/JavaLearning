package day17_25072025;

class Parent 
{
    public void show() 
    {
        System.out.println("Parent Method");
    }
}
public class MethodOverridingDemo extends Parent {

	public void show()
	{
		System.out.println("Child Method");
	}
  
	public static void main(String[] args) {
		MethodOverridingDemo mod= new MethodOverridingDemo();
		mod.show();
		
	}

}
