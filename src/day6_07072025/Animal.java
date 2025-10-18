package day6_07072025;

public class Animal {

		public void run()
		{
			System.out.println("I am running");	
		}
		
		public void bark()
		{
			System.out.println("I am barking");	
		}
		
		public String name(String nm)
		{
		  System.out.println("My name is :" +nm);
			return nm;
		}
		
		public int age(int ag)
		{
		  System.out.println("My Age is : " +ag);
			return ag;
		}
		
		public boolean action(boolean ac)
		{
		  System.out.println("Dog is sleeping : " +ac);
			return ac;
		}
		
		public double weight(double wg)
		{
		  System.out.println("Dog weight is : " +wg);
			return wg;
		}
		
		public static void main(String [] args){
		Animal dog=new Animal();
		dog.run();
		dog.bark();
		dog.name("Pug");
		dog.age(7);
		dog.action(true);
		dog.weight(75);
		
		}			
	}

