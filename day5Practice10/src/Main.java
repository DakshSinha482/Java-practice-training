import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Pizza f1 = new Pizza();
        Burger f2 = new Burger();
        System.out.println("Enter price of Pizza: ");
        int p = sc.nextInt();
        System.out.println("Enter price of Burger: ");
        int b = sc.nextInt();
        System.out.println("Enter quantity of Pizza: ");
        int q1 = sc.nextInt();
        System.out.println("Enter quantity of Burger: ");
        int q2 = sc.nextInt();
        f1.setPrice(p);
        f2.setPrice(b);
        f1.calculatePrice(q1);
        f2.calculatePrice(q2);
        f1.displayItemDetail();
        f2.displayItemDetail();


    }
}
interface FoodItem
{
    double calculatePrice(int quantity);
    void displayItemDetail();
}
class Pizza implements FoodItem
{
    int price = 0;
    int q;

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override

    public double calculatePrice(int quantity) {
        q = quantity;
        return getPrice()*quantity;
    }

    @Override
    public void displayItemDetail() {
        System.out.println("Price of Pizza "+price+"\nQuantity ordered: "+q+"\nTotal price for ordered pizzas: "+calculatePrice(q));
    }
}
class Burger implements FoodItem
{
    int price = 0;
    int q;

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override

    public double calculatePrice(int quantity) {
        q = quantity;
        return getPrice()*quantity;
    }

    @Override
    public void displayItemDetail() {
        System.out.println("Price of Burger "+price+"\nQuantity ordered: "+q+"\nTotal price for ordered burgers: "+calculatePrice(q));
    }
}