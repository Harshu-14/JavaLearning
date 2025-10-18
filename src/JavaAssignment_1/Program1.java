// Write a program to make a Simple Calculator using Switch Case.

package JavaAssignment_1;

public class Program1 {

	public static void main(String[] args) {
        int a=5, b=10;
        int operator = 1;
        
        switch(operator) {
        case 1:
        	System.out.println("Addition of A & B :" +(a+b));
        	break;
        
        case 2:
        	System.out.println("Subtraction of A & B :" +(a-b));
        	break;
        	
        case 3:
        	System.out.println("Multiplication of A & B :" +(a*b));
        	break;
        	
        case 4:
        	System.out.println("Division of A & B :" +(a/b));
        	break;
        	
        case 5:
        	System.out.println("Modulus of A & B :" +(a%b));
        	break;
        	
        default:
        		System.out.println("Invalid");
        }
     
	}

}
