import java.util.*;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String str1 = sc.nextLine();
        System.out.println("Enter the portion of string to view: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        String str2 = str1.trim();
        System.out.println(str2.substring(a-1,b-1).toUpperCase());

    }
}