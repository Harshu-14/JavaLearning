// Write a Java program to Compute Sum and Average of Array Elements

package ArrayAssignmnet;

public class Program1 {

	public static void main(String[] args) {
     int a[] = { 10, 50, 100, 150, 200,250 };
     int sum=0;
     
     for(int i=0; i<a.length; i++)
     {
    	 sum+= a[i];
     }

     System.out.println("The Sum of Array is :" +sum);
     System.out.println("The Average of Array is :" +sum/a.length);
     
  }
}