
public class Main
{

    public static void main(String[] args)
    {

        Main outer = new Main();
        Main.Inner1 inner1= outer.new Inner1();
        Main.Inner2 inner2 = new Main.Inner2();
        inner1.show();
        inner2.show();



    }
    class Inner1
    {
        void show()
        {
            System.out.println("This is local Inner class.");
        }

    }
    static class Inner2
    {
        void show()
        {
            System.out.println("This is static Inner class.");
        }

    }
}