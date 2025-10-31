// s= I love java  and reverse the sub string 

package JavaAssignment_1;

public class ReverseSubString {

	public static void main(String[] args) {
			
	String s = "I love Java Programming";
	String reverse = " ";
	
	
	for (int i = s.length()-1; i>=0; i--)
	{
		reverse = reverse + s.charAt(i);
	}
	
   System.out.println("Reversed String is: " +reverse);
  
	//String reverse = new StringBuilder(s).reverse().toString();
	//System.out.println(reverse);

	}

}
