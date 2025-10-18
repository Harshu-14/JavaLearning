package day4_02072025;

public class NestedIfElseStatement {

	public static void main(String[] args) {
		int marks=10;
		if(marks>=35 && marks<=100)
		{
			System.out.println("Just Pass");
		}
		if(marks>=46)
		{
			System.out.println("Second Class");
		}
		if(marks>=60)
		{
			System.out.println("First Class");
		}
		if(marks>=75 && marks<=100)
		{
			System.out.println("Distinction");
		}
	   else
	   {
		System.out.println("Fail");
	   }
    }
}
