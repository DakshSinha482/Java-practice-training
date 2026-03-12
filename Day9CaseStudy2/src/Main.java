import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of Students: ");
        int i = sc.nextInt();
        int k = 1;
        HashMap<Integer,Student> studentMarksMap = new HashMap<>();
        while(i > 0)
        {
            System.out.println("Enter name of Student: ");
            String name = sc.next();
            System.out.println("Enter marks of "+name+" : ");
            int marks = sc.nextInt();
            studentMarksMap.put(k,new Student(name,marks));
            k++;
            i--;
        }
        System.out.println("Original Record: ");
        for(Map.Entry<Integer,Student> s: studentMarksMap.entrySet())
        {

            Student s1 = s.getValue();
            System.out.println(s.getKey()+"  "+s1);
        }
        boolean flag = true;
        while(flag) {
            System.out.println("Do you wish to delete a record? y/n");
            String choice = sc.next().toLowerCase().trim();
            if (choice.equals("y")) {
                System.out.println("Enter the index of record you wish to delete: ");
                int l = sc.nextInt();
                studentMarksMap.remove(l);
            } else {
                flag = false;
            }
        }

        System.out.println("Updated Record: ");
        for(Map.Entry<Integer,Student> s: studentMarksMap.entrySet())
        {

            Student s1 = s.getValue();
            System.out.println(s.getKey()+"  "+s1);
        }
    }
}
class Student
{
    String name;
    int marks;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
    Student(String name, int marks)
    {
        setName(name);
        setMarks(marks);

    }

    @Override
    public String toString()
    {
        return getName()+" "+getMarks();
    }
}
