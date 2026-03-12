import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Payment pay1 ;
        double amount;
        String option;
        boolean paid = false;
        while(!paid)
        {
            System.out.println("Enter the mode of payment: \nu for UPI \nd for Debit Card \nc for Credit Card \np for PayPal");
            String choice = sc.next().toLowerCase();
            switch(choice)
            {
                case "u":
                    System.out.println("Enter the amount: ");
                    amount = sc.nextDouble();
                    pay1 = new UPI();
                    pay1.makePayment(amount);
                    System.out.println("Do you wish to proceed: y/n");
                    option = sc.next().toLowerCase();
                    if(option.equals("y")) {
                        pay1.generateReceipt();
                        paid = true;
                    }
                    break;
                case "d":
                    System.out.println("Enter the amount: ");
                    amount = sc.nextDouble();
                    pay1 = new DebitCard();
                    pay1.makePayment(amount);
                    System.out.println("Do you wish to proceed: y/n");
                    option = sc.next().toLowerCase();
                    if(option.equals("y")) {
                        pay1.generateReceipt();
                        paid = true;
                    }
                    break;
                case "c":
                    System.out.println("Enter the amount: ");
                    amount = sc.nextDouble();
                    pay1 = new CreditCard();
                    pay1.makePayment(amount);
                    System.out.println("Do you wish to proceed: y/n");
                    option = sc.next().toLowerCase();
                    if(option.equals("y")) {
                        pay1.generateReceipt();
                        paid = true;
                    }
                    break;
                case "p":
                    System.out.println("Enter the amount: ");
                    amount = sc.nextDouble();
                    pay1 = new PayPal();
                    pay1.makePayment(amount);
                    System.out.println("Do you wish to proceed: y/n");
                    option = sc.next().toLowerCase();
                    if(option.equals("y")) {
                        pay1.generateReceipt();
                        paid = true;
                    }
                    break;
                default:
                    System.out.println("invalid mode of payment selected.");

            }
        }

    }
}
interface Payment
{

    void makePayment(double payment);
    void generateReceipt();
}
class UPI implements Payment
{
    public double amount = 0.0;
    @Override
    public void makePayment(double payment)
    {
        amount = payment;
        System.out.println("The payment method selected is UPI, for amount: "+payment);

    }

    @Override
    public void generateReceipt()
    {
        System.out.println(amount+" successfully debited, Thank you for using UPI.");

    }
}
class CreditCard implements Payment
{
    public double amount = 0.0f;
    public void makePayment(double payment)
    {
        amount = payment;
        System.out.println("The payment method selected is Credit Card, for amount: "+payment);

    }
    public void generateReceipt()
    {
        System.out.println(amount+" successfully debited, Thank you for using Credit Card.");

    }
}
class DebitCard implements Payment
{
    public double amount = 0.0f;
    public void makePayment(double payment)
    {
        amount = payment;
        System.out.println("The payment method selected is Debit Card, for amount: "+payment);

    }
    public void generateReceipt()
    {
        System.out.println(amount+" successfully debited, Thank you for using Debit Card.");

    }
}
class PayPal implements Payment
{
    public double amount = 0.0f;
    public void makePayment(double payment)
    {
        amount = payment;
        System.out.println("The payment method selected is Paypal, for amount: "+payment);

    }
    public void generateReceipt()
    {
        System.out.println(amount+" successfully debited, Thank you for using Paypal.");

    }
}