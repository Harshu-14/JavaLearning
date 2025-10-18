//  Write a Java program to concatenate Two Arrays using arraycopy

package ArrayAssignmnet;

import java.util.Arrays;

public class Program4 {

	public static void main(String[] args) {
		String s1[] = {"Harshitha", "SureshBabu"};
		String s2[] = {"Chiranth", "Rashmi"};
		String concat[] = new String [s1.length+s2.length];
		
		System.out.println(concat.length);
		
	
		System.arraycopy(s1, 0, concat, 0, s1.length);
		System.arraycopy(s2, 0, concat, s1.length, s2.length);
		System.out.println(Arrays.toString(concat));

	}

}
