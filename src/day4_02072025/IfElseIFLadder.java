package day4_02072025;

public class IfElseIFLadder {

	public static void main(String[] args) {
		int marks=33;
		if(marks>=35 && marks<=45)
		{
			System.out.println("Pass");
		}
		else if(marks>=46 && marks<=59)
		{
			System.out.println("Second Class");
		}
		else if(marks>=60 && marks<=74)
		{
			System.out.println("First Class");
		}
		else if(marks>=75 && marks<=100)
		{
			System.out.println("Distinction");
		}
		else 
		{
			System.out.println("Fail");
		}
	}

}
