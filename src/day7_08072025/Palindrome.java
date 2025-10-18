package day7_08072025;

public class Palindrome {

	public static void main(String[] args) {

		int num = 121; 
		int reverse = 0;
		int n = num; 
		
		while(num>0)
		{
			int remainder = num %10;
			reverse = reverse * 10 + remainder;
			num = num/10;	
		}
		   if(n == reverse)
		   {
			    System.out.println("It is a Palindrome");	
		   }
	        else
	        {
	        	System.out.println("It is not a Palindrome");
	        }
	        
		}
}
	

