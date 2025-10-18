// Java Program to Find Second Largest and Smallest Elements in an Array

package ArrayAssignmnet;

public class Program6 {

	public static void main(String[] args) {
		
				int a[] = { 20,40,60,80,10,120 };
				
				for (int i = 0; i < a.length; i++) {
					for (int j = i; j < a.length; j++) {
						if(a[i]<a[j]) {
							int temp = a[j];
							a[j]=a[i];
							a[i]=temp;
						}
					}
				}
					
					System.out.println("The Secong Largest and Second Smallest Number is: " + a[0] +" and "+a[1]);
		}

	}
