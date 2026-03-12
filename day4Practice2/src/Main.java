
public class Main extends SingleInheritance{
    public static void main(String[] args)
    {
    Main m1 = null;
    Main m2 = m1;
    new Main();
    Main m3 = new Main();
    System.gc();
    Child child = new Child();
    child.character();
    child.display();
        System.out.println(child.version);

        m3.show();
        Demo d1 = new Demo();
        d1.display();


    }
    public void show()
    {
        System.out.println(a+" no private access here "+c+" "+d);

    }
    public void finalize()
    {
        System.out.println("Garbage is being collected.");
    }
}
class Demo extends Main
{
    public void show()
    {
        System.out.println(a+" no private access here "+c+" "+d);

    }
}