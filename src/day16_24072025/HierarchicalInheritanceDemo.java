package day16_24072025;

class Dad 
{
   public void d()
   {
	   System.out.println("Dad Method");
   }
}

class Sis extends Dad
{
	public void s()
	   {
		   System.out.println("Sis Method");
	   }
}

class Bro extends Dad
{
	public void b()
	   {
		   System.out.println("Bro Method");
	   }
}

public class HierarchicalInheritanceDemo extends Dad{

	public void my()
	   {
		   System.out.println("My Method");
	   }
	
	public static void main(String[] args) {
          Dad d = new Dad();
          d.d();
          
          Sis s = new Sis();
          s.d();
          s.s();
          
          Bro b = new Bro();
          b.d();
          b.b();

          HierarchicalInheritanceDemo hid= new HierarchicalInheritanceDemo();
          hid.d();
          hid.my();
         
          
	}

}
