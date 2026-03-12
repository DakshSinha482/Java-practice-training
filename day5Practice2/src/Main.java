public class Main
{

    public static void main(String[] args) {
        CalculatorChildren c1 = new CalculatorChildren(5);
    }
}
class CalculatorParent
{
    CalculatorParent(int sum, int num)
    {
        System.out.println("Difference of sum and num: "+(sum-num));
    }
}
class CalculatorChildren extends CalculatorParent
{
    CalculatorChildren(int num, float square)
    {
        super((int)square+num , num);
        System.out.println("Sum  of square and number: "+num+square);
    }
    CalculatorChildren(int num)
    {
        this(num*num,num);
        float square = num*num;
        int sum = (int) square + num;
        System.out.println("Square of number: "+square);




    }

}