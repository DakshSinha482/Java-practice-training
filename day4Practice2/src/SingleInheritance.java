public class SingleInheritance
{
    int version = 10;
    public int a =12;
    private int b = 20;
    protected int c = 15;
    int d = 42;
    void character()
    {
        System.out.println("Characters of parent.");

    }
    void display()
    {
        System.out.println("This is level one");
        System.out.println(a+" "+b+" "+c+" "+d);
    }
}
class Child extends SingleInheritance
{
    int version = 12;
    void display()
    {
        super.display();
        int version = 15;
        System.out.println("This is level 2 and current version is  "+version+" first version was "+super.version);
        System.out.println(a+" no private access here "+c+" "+d);
    }


}