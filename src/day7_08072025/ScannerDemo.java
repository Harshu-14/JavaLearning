package day7_08072025;

import java.util.Scanner;

public class ScannerDemo {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your Name : ");	
		String name=sc.nextLine();
		System.out.println("My Name is :" +name);

		System.out.println("Enter your Age : ");	
		int age=sc.nextInt();
		System.out.println("My Age is :" +age);

		System.out.println("Enter a Boolean value : ");	
		boolean bl=sc.nextBoolean();
		System.out.println("Boolean is : " +bl);

		System.out.println("Enter your height : ");	
		float fl=sc.nextFloat();
		System.out.println("My height is : " +fl);
 
		System.out.println("Enter your weight : ");	
		double db=sc.nextDouble();
		System.out.println("My weight is :" +db);

		System.out.println("Enter your Mobile Number : ");	
		long l=sc.nextLong();
		System.out.println("My Mobile Number is :" +l);	
		
		System.out.println("Enter Byte value : ");	
		byte b=sc.nextByte();
		System.out.println("Byte value is : " +b);
		
		System.out.println("Enter Short value : ");	
		short s=sc.nextByte();
		System.out.println("Short value is : " +s);
			
	}

}
 