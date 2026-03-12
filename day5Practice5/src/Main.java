public class Main {
    public static void main(String[] args)
    {

        Employee e1 = new Employee(12,"Sarthak");
        Employee e2 = new Employee(25,"Anisha");
        e1.doWork();
        e2.doWork();
    }
}
class Person
{
    int empID;
    String name;

    public int getEmpID() {
        return empID;
    }

    public void setEmpID(int empID) {
        this.empID = empID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
interface Workable
{
    void doWork();

}
class Employee extends Person implements Workable
{
    Employee(int empID,String name)
    {
        setName(name);
        setEmpID(empID);
    }
    public void doWork()
    {
        System.out.println(getName()+" with employee ID "+getEmpID()+" has completed the assigned tasks.");
    }
}