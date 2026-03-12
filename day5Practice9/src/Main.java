import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        SmartHomeAppliances s1 = new Light();
        SmartHomeAppliances s2 = new Fan();
        SmartHomeAppliances s3 = new AC();
        SmartHomeAppliances s4 = new SmartTV();
        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        while(flag)
        {
            System.out.println("Do you wish to turn on or off any device? y/n");
            String option = sc.next().toLowerCase();
            if(option.equals("n"))
                flag = false;
            else
            {
                System.out.println("What would you like to perform:  \n1.on  \n2.off");
                int choice = sc.nextInt();
                if(choice == 1)
                {
                    System.out.println("Choose the appliance you want to switch on: \n1.Light \n2.Fan \n3.AC \n4.SmartTV \n5. Exit");
                    int app = sc.nextInt();
                    switch (app)
                    {
                        case 1:
                            s1 = new Light();
                            s1.turnOn();
                            break;
                        case 2:
                            s2 = new Fan();
                            s2.turnOn();
                            break;
                        case 3:
                            s3 = new AC();
                            s3.turnOn();
                            break;
                        case 4:
                            s4 = new SmartTV();
                            s4.turnOn();
                            break;
                        case 5:
                            flag = false;
                            break;
                        default:
                            System.out.println("Invalid appliance selected.");


                    }
                }
                else if(choice == 2)
                {
                    System.out.println("Choose the appliance you want to switch off: \n1.Light \n2.Fan \n3.AC \n4.SmartTV \n5. Exit");
                    int app = sc.nextInt();
                    switch (app)
                    {
                        case 1:
                            s1 = new Light();
                            s1.turnOff();
                            break;
                        case 2:
                            s2 = new Fan();
                            s2.turnOff();
                            break;
                        case 3:
                            s3 = new AC();
                            s3.turnOff();
                            break;
                        case 4:
                            s4 = new SmartTV();
                            s4.turnOff();
                            break;
                        case 5:
                            flag = false;
                            break;
                        default:
                            System.out.println("Invalid appliance selected.");

                    }
                }

            }
        }

        s1.deviceStatus();
        s2.deviceStatus();
        s3.deviceStatus();
        s4.deviceStatus();

    }
}
interface SmartHomeAppliances
{
    void turnOn();
    void turnOff();
    void deviceStatus();

}
class Light implements SmartHomeAppliances
{
    boolean status = false;
    public void turnOn()
    {
        if(status)
            System.out.println("Light is already switched on!");
        status = true;
    }
    @Override
    public void turnOff()
    {
        if(!status)
            System.out.println("Light is already switched off!");
        status = false;
    }



    @Override
    public void deviceStatus()
    {
        String word ;
        if(status)
            word = "on";
        else
            word = "off";
        System.out.println("Light is "+word);

    }
}
class Fan implements SmartHomeAppliances
{
    boolean status = false;
    public void turnOn()
    {
        if(status)
            System.out.println("Fan is already switched on!");
        status = true;
    }
    @Override
    public void turnOff()
    {
        if(!status)
            System.out.println("Fan is already switched off!");
        status = false;
    }



    @Override
    public void deviceStatus()
    {
        String word ;
        if(status)
            word = "on";
        else
            word = "off";
        System.out.println("Fan is "+word);

    }
}
class AC implements SmartHomeAppliances
{
    boolean status = false;
    public void turnOn()
    {
        if(status)
            System.out.println("AC is already switched on!");
        status = true;
    }
    @Override
    public void turnOff()
    {
        if(!status)
            System.out.println("AC is already switched off!");
        status = false;
    }



    @Override
    public void deviceStatus()
    {
        String word ;
        if(status)
            word = "on";
        else
            word = "off";
        System.out.println("AC is "+word);

    }
}
class SmartTV implements SmartHomeAppliances
{
    boolean status = false;
    public void turnOn()
    {
        if(status)
            System.out.println("TV is already switched on!");
        status = true;
    }
    @Override
    public void turnOff()
    {
        if(!status)
            System.out.println("TV is already switched off!");
        status = false;
    }



    @Override
    public void deviceStatus()
    {
        String word ;
        if(status)
            word = "on";
        else
            word = "off";
        System.out.println("TV is "+word);

    }
}
