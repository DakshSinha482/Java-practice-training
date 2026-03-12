import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of Students: ");
        int i = sc.nextInt();
        ArrayList<String> studentList = new ArrayList<>();
        while(i > 0)
        {
            System.out.println("Enter name of Student: ");
            String name = sc.next();
            studentList.add(name);
            i--;
        }
        i = 1 ;
        for(String name : studentList)
            System.out.println((i++)+": "+name);
    }
}
