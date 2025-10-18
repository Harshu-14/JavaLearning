package day2_30062025;

public class DataType {

	public static void main(String[] args) {
		byte b=12; // it occupies 1 byte memory
		System.out.println("Value of byte: "+b);

		short s=32767; // it occupies 2 byte memory
		System.out.println("Value of short: "+s);

		int i=10; // it occupies 4 byte memory
		System.out.println("Value of int: "+i);
		
		long l= -92233768780975768L; // it occupies 8 byte memory
		System.out.println("Value of long: "+l);

		float f=123.589989438593459074305739475934759347530F; // can store 6 to 7 decimal digit and occupies 4 bytes
		System.out.println("Value of float: "+f);

		double d=123.76995465996760384937883288755888546788086566; // // can store 15-16 decimal digit and occupies 8 bytes
		System.out.println("Value of double: "+d);
		
		boolean b1=true; // it occupies 1 bytes
		System.out.println("Value of Boolean: "+b1);

		char c= 256; // it occupies only 2 bytes
		System.out.println("Value of char : "+c);
		
		String str = "Harshitha Harshith";
		System.out.println("Value of String : "+str);
		
	}

}
