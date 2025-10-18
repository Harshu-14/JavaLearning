package Assignment_2;

public class StaticVariables {

    static class Employee {
        String name;
        int id;
        static String CompanyName = "TechCorp";

        public Employee(String name, int id) {
            this.name = name;
            this.id = id;
        }

        public void EmployeeInfo() {
            System.out.println("Employee Name: " + name);
            System.out.println("Employee ID: " + id);
            System.out.println("Company Name: " + CompanyName); // fixed case
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Gagana", 101);
        Employee e2 = new Employee("Chiranth", 105);

        e1.EmployeeInfo();
        e2.EmployeeInfo();

    
        Employee.CompanyName = "Cerner";
        e1.EmployeeInfo();
      
    }
}
