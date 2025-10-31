package PractisePrograms;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in); 
			System.out.print("Enter a string: "); 
			String input = sc.nextLine();
			char ch;
			String str = "";
			
			for (int i = 0; i < input.length(); i++)
			{ 
			ch = input.charAt(i);
			str = ch + str;
			}
			System.out.println("Reversed String is : " + str);

	}

}
