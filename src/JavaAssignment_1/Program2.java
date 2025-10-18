// Write a program to find the factorial of a number using loops.

package JavaAssignment_1;

public class Program2 {

	public static void main(String[] args) {
		int num = 9;
		int fact = 1;
		
		for ( int i=1; i<=num; i++) 
			fact = fact*i;
		{
			System.out.println("Factorial Number of " +num+ " is : " +fact);
		}
	   
	}

}
