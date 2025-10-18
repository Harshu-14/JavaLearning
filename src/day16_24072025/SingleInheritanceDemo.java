package day16_24072025;

// In the same file we cannot take 2 classes as public

class Papa {
	public void papamethod() {
		System.out.println("Papa Method"); 
	}	
}

public class SingleInheritanceDemo extends Papa {

	public static void main(String[] args) {
		Papa p = new Papa();
        p.papamethod(); // Calling method using parent class object
        
        SingleInheritanceDemo  sid = new SingleInheritanceDemo();
        sid.papamethod(); // Inherited method from Papa class
	}
}
