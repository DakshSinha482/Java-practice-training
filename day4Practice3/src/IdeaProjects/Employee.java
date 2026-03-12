package IdeaProjects;

import java.util.Random;
import java.util.Scanner;
public class Employee {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name of Employee: ");
        String fullName = sc.nextLine().toLowerCase();
        System.out.println("Enter department of employee: ");
        String dept = sc.nextLine().toLowerCase();
        String[] name = fullName.split(" ");
        Employee obj = new Employee();
        String deptCode;
        if (dept.length() >= 3)
            deptCode = dept.substring(0, 3);
        else
            deptCode = dept;
        String generatedUsername = obj.usernameGenerator(name[0],deptCode);
        System.out.println(generatedUsername);
        System.out.println("Do you want to modify username? YES/NO");
        String choice = sc.next();
        String newUsername = "";
        if(generatedUsername.equals("Invalid Username"))
        {
            newUsername = sc.next();
        }
        else
        {
            if (choice.toUpperCase().equals("YES")) {
                newUsername = sc.next();

            } else
            {
                newUsername = generatedUsername;
            }
        }
        System.out.println("Final Username : "+newUsername.toLowerCase());




    }
    String usernameGenerator(String name, String department)
    {
        Random rand = new Random();
        int min = 10, max = 99;
        int randomNum = rand.nextInt(max-min+1) + min;

        String result = new StringBuilder(name).append(department).append(randomNum).append("_corp").toString();
        return result.length() > 20 ? "Invalid Username" : result;




    }
}