package Assignment_2;

public class InstanceVariables {

    public static void main(String[] args)
    {
        Student s1 = new Student("Harsha", 25);
        Student s2 = new Student("Cherry", 22);

        s1.display();
        s2.display();
    }
}

class Student 
{  
    String name;
    int age;

    public Student(String studentName, int studentAge)
    {
        name = studentName;
        age = studentAge;
    }

    public void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }
}
