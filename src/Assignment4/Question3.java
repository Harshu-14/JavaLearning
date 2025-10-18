package Assignment4;

	public class Question3 {
	    private void display() {
	        System.out.println("GeeksforGeeks");
	    }

	    public void callDisplay() {
	        display();  // ✅ Can call private method internally
	    }
	}

	class B {
	    public static void main(String[] args) {
	        Question3 obj = new Question3();
	        obj.callDisplay();  // ✅ Indirect access
	    }
	}
