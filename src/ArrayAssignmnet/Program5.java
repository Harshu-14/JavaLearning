// Java Program to Find Largest Two Numbers in an Array

package ArrayAssignmnet;

public class Program5 {

	public static void main(String[] args) {
		int a[] = { 10,20,30,40,50,60,70,80,110 };
		
		for (int i = 0; i < a.length; i++) {
			for (int j = i; j < a.length; j++) {
				if(a[i]<a[j]) {
					int temp = a[j];
					a[j]=a[i];
					a[i]=temp;
				}
			}
		}
			
			System.out.println("The Largest Number is: " + a[0] +" and "+a[1]);
	}

}
