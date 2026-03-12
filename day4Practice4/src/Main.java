public class Main {
    public static void main(String[] args)
    {
        Car car = new Car();
        Truck truck = new Truck();
        car.display();
        car.showThis();
        truck.display();
        truck.show();

    }
}
class Transport
{
    String transport = "All are modes of transport";
    void showThis()
    {
        System.out.println(transport);
    }
}
class Vehicle extends Transport
{
    String transport = "Vehicle";
    void display()
    {
        System.out.println(transport+" has tyres");
    }
}
class Car extends Vehicle
{
    String transport = "Car";
    void display()
    {
        System.out.println(transport+" has tyres");
    }
}
class Truck extends Vehicle
{
    String transport = "Truck";
    void display()
    {
        System.out.println(transport+" has tyres");
    }
    void show()
    {
        System.out.println(transport+" is also a type of "+super.transport);
    }
}