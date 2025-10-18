package Assignment_2;

public class LocalVariables {

	 public void add(int x, int y)
	 {
	        int a = x;
	        int b = y;
	        System.out.println("Addition of A and B: " + (a + b));
	    }
	    public void sub() 
	    {
	        int a = 50;
	        int b = 20;
	        System.out.println("Subtraction of A and B: " + (a - b));
	    }

	  
	    public static void main(String[] args) {
	        LocalVariables l = new LocalVariables();
	        l.add(25, 30);
	        l.sub();
	    }
	}
