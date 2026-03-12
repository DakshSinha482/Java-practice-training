
public class EmployeeDetails
{
    static int employeeID = 1;
    String name = "";
    int salary = 0;
    String role = "";
    public static void main(String[] args)
    {
        EmployeeDetails e1 = new EmployeeDetails("Shubham",750000,"Software Developer");
        EmployeeDetails e2 = new EmployeeDetails("Kritika",1250000,"UX Designer");
        EmployeeDetails e3 = new EmployeeDetails("Arjit",1050000,"Data Analust");
        e1.display();
        e2.display();
        e3.display();
        System.out.println("Total Employees: "+(employeeID-1));

    }
    EmployeeDetails(String name,int salary, String role)
    {
        this.name = name;
        this.salary = salary;
        this.role = role;


    }
    void display()
    {
        System.out.println("Name: "+name+"\nEmployee ID: "+employeeID+"\nRole: "+role+"\nSalary: "+salary);
        employeeID++;
        System.out.println();
    }

}