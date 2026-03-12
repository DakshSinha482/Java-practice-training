import java.util.Scanner;
public class EmployeeManagementSystem
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of employees: ");
        int employeeNumber = sc.nextInt();
        for(int i = 0; i < employeeNumber; )
        {
            System.out.println("Enter Employee ID: ");
            int empID = sc.nextInt();
            System.out.println("Enter Employee name: ");
            String name = sc.next();
            System.out.println("Enter salary of employee: ");
            int salary = sc.nextInt();


            System.out.println("Enter employee type: \np for PermanentEmployee \nc for ContractEmployee");
            String input = sc.next().toLowerCase();
            if(input.equals("p"))
            {
                PermanentEmployee pe = new PermanentEmployee(empID,name,salary);
                pe.calculateSalary();
                pe.additionalBenefits();
                i++;

            }
            else if(input.equals("c"))
            {
                ContractEmployee ce = new ContractEmployee(empID,name,salary);

                ce.calculateSalary();

                ce.additionalBenefits();
                i++;
            }
            else
            {
                System.out.println("Invalid employee type");

            }

        }






    }
}

class Employee
{
    private int employeeID,basicSalary;
    private String name;

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public int getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(int basicSalary) {
        this.basicSalary = basicSalary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    void calculateSalary()
    {

    }
}
class PermanentEmployee extends Employee
{
    PermanentEmployee( int employeeID,String name,int basicSalary)
    {
        setEmployeeID(employeeID);
        setName(name);
        setBasicSalary(basicSalary);
    }
    int permanentEmployeeSalary = 0;

    @Override
    void calculateSalary()
    {


        permanentEmployeeSalary  += getBasicSalary();

    }

    void additionalBenefits()
    {
        float hra =  (0.2f * permanentEmployeeSalary);
        float da =  (0.1f * permanentEmployeeSalary);
        System.out.println("Total salary for Permanent Employee Category: "+permanentEmployeeSalary+"\nHRA : "+hra+"\nDA: "+da);
    }
}
class ContractEmployee extends Employee
{
    ContractEmployee( int employeeID,String name,int basicSalary)
    {
        setEmployeeID(employeeID);
        setName(name);
        setBasicSalary(basicSalary);
    }
    int contractEmployeeSalary = 0;

    @Override
    void calculateSalary()
    {

        contractEmployeeSalary  += getBasicSalary();

    }
    void additionalBenefits()
    {
        float ca =  (0.15f * contractEmployeeSalary);

        System.out.println("Total salary for Contract Employee Category: "+contractEmployeeSalary+"\nCA : "+ca);
    }
}