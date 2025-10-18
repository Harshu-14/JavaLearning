// Write a program to print Fibonacci series.

package JavaAssignment_1;

public class Program3 {

	public static void main(String[] args) {
		int num1=0;
		int num2=1;
		int sum;
		
		for(int i=0; i<8; i++) {
         System.out.println(num1);
         sum=num1+num2;
         num1=num2;
         num2=sum;
	}
  }
}
