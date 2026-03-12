import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter a string: ");
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String modified = input.toLowerCase().trim();
        int len = modified.length();
        String vowel = "aeiou";
        int count = 0;

        for(int i = 0; i < len; i++)
        {
            char c = modified.charAt(i);
            if(vowel.indexOf(c) != -1)
            {
                count++;

            }
        }
        System.out.println("Number of Vowels: "+count );
    }
}