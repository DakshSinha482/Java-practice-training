import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Notification n1;
        System.out.println("Enter the message: ");
        String message = sc.nextLine();
        System.out.println("Enter the medium of notification for sending the message: \ne for E-MAIL\ns for SMS \np for Push Notification");
        String choice = sc.next().toLowerCase();
        switch (choice) {
            case "e" :
                n1 = new EmailNotification();
                n1.sendNotification(message);
                break;
            case "s" :
                n1 = new SMSNotification();
                n1.sendNotification(message);
                break;
            case "p" :
                n1 = new PushNotification();
                n1.sendNotification(message);
                break;
            default :
                System.out.println("Invalid choice, please try again after some time.");
                System.exit(1);

        }


    }
}
interface Notification
{
    void sendNotification(String message);
}
class EmailNotification implements Notification
{

    @Override
    public void sendNotification(String message)
    {

        System.out.println("Message through email notification: "+message);
    }
}
class SMSNotification implements Notification
{

    @Override
    public void sendNotification(String message)
    {

        System.out.println("Message through sms notification: "+message);
    }
}
class PushNotification implements Notification
{

    @Override
    public void sendNotification(String message)
    {

        System.out.println("Message through push notification: "+message);
    }
}
