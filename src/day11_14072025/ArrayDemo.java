package day11_14072025;

public class ArrayDemo {

	public static void main(String[] args) {
	int []a = new int [6];
	  a[0] = 10;
	  a[1] = 20;
	  a[2] = 30;
	  a[3] = 40;
	  a[4] = 50;
	 
	  System.out.println(a.length);
	  // System.out.println(a[4]);
	  
	  for(int i=0; i<a.length;i++)
	  {
		  System.out.print(a[i]+ " ");
	  }
	  	 for(int i: a) 
	  	 {
	  		System.out.println(i);
	  	 }
	  
	  	  String [] b = { "Harsha", "Harshitha", "Chintu", "Cherry"} ;
	  	  for (String x: b)
	  	  {
	  		System.out.println(x);
	  	  }
	}
	

}
