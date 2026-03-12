import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        Employee e1 = new Employee("Aryan","012","23044");
        Employee e2 = new Employee("Rohan","023","95044");
        Employee e3 = new Employee("Sam","007","67044");
        Employee1 e4 =  new Employee1("Rohan","022","2374");
        Employee1 e5 =  new Employee1("Krish","035","897634");
        HashMap<String,Employee> map = new HashMap<>();
        HashMap<String,Employee1> map1 = new HashMap<>();
        map1.put(e4.getEid(),e4);
        map1.put(e5.getEid(),e5);

        map.put(e1.getEid(),e1);
        map.put(e2.getEid(),e2);
        map.put(e3.getEid(),e3);
        map.putAll(map1);
        map1.clear();
        for(Map.Entry<String,Employee> e : map.entrySet())
        {
            Employee obj = e.getValue();
            System.out.println(e.getKey()+" "+obj);
        }
        for(Map.Entry<String,Employee1> e : map1.entrySet())
        {
            Employee obj = e.getValue();
            System.out.println(e.getKey()+" "+obj);
        }




    }
}
class Employee
{
    String ename,eid,salary;

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public String getEid() {
        return eid;
    }

    public void setEid(String eid) {
        this.eid = eid;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public Employee(String ename, String eid, String salary) {
        setEname(ename);
        setEid((eid));
        setSalary(salary);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "ename='" + getEname() + '\'' +
                ", salary='" + getSalary() + '\'' +
                '}';
    }
}
class Employee1 extends  Employee
{
    String ename,eid,salary;

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public String getEid() {
        return eid;
    }

    public void setEid(String eid) {
        this.eid = eid;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public Employee1(String ename, String eid, String salary) {
        super(ename,eid,salary);
        setEname(ename);
        setEid((eid));
        setSalary(salary);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "ename='" + getEname() + '\'' +
                ", salary='" + getSalary() + '\'' +
                '}';
    }
}