package Assignment4;

class MyClass 
{  
   
    public void get() 
    {
        System.out.println("This is a public method!");
    }   
        
}

public class PublicspecifersDemo 
{
    public static void main(String[] args) 
    {
        MyClass mc = new MyClass();
        mc.get();
       
    }
}
