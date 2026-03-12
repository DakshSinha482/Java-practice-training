import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter a string: ");
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String modified = new StringBuilder(input).reverse().toString();

        System.out.println("Reversed string: "+modified);
    }
}