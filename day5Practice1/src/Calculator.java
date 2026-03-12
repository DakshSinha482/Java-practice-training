public class Calculator
{
    Calculator(int num,float square)
    {
        this((int)square+num , num);
        System.out.println("Sum  of square and number: "+num+square);
    }
    Calculator(int num)
    {
        this(num,(float)num*num);
        float square = num*num;
        int sum = (int) square + num;
        System.out.println("Square of number: "+square);




    }
    Calculator(int sum,int num)
    {
        System.out.println("Difference of sum and num: "+(sum-num));
    }
    public static void main(String[] args) {
        Calculator c1 = new Calculator(5);
    }
}