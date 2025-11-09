public class Employee
 {
    String name;
    int emp_id;
    
    Employee(String name,int emp_id)
    {
        this.name= name;
        this.emp_id= emp_id;
    }
  public static void main(String[] args)
  {
     Employee e1 =new Employee("DEEP",101);
     Employee e2 =new Employee("abc",44);
  
  // Print the employee details to verify
  System.out.println("Employee 1 Name: " + e1.name +", Empl0yee 2 id: "+ e1.emp_id);
  System.out.println("Employee 2 Name: " + e2.name +", Employee ID: " + e2.emp_id);
  }
}
