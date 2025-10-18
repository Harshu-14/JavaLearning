package day3_01072025;

public class ArithmeticOperators {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		double c = (double)a/(double)b;
		
		System.out.println("Addition of A & B: " +(a+b));
		System.out.println("Subtraction of A & B: " +(a-b));
		System.out.println("Multiplication of A & B: " +(a*b));
		System.out.println("Division of A & B: " +(a/b));
		System.out.println("Division of A & B: " +(b/a));
		System.out.println("Modulus of A & B: " +(a%b));
		System.out.println("Modulus or Remainder of A & B: " +(b%a));
		
		System.out.println(c);
		
		System.out.println(++a);
		System.out.println(a);
		
		System.out.println(--b);
		System.out.println(b);
		
		
	}

}
