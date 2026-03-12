public class Main {
    public static void main(String[] args) {
        Calculation calc = new SmartCalculator("Casio");
        calc.add(5);
        calc.add(5, 10);
        calc.add(5, 10, 20);
        Shape s1 = new Circle(3);
        Shape s2 = new Square(4);
        s1.area();
        s2.area();
        Shape.showCompany();
        s1.displayShapeType();
        s2.displayShapeType();
    }
}

interface Calculation {
    void add(int x);
    void add(int x, int y);
    void add(int x, int y, int z);
}

class BaseCalculator {
    String brand;

    BaseCalculator() {
        System.out.println("BaseCalculator Default Constructor Called");
    }

    BaseCalculator(String brand)
    {
        this();
        this.brand = brand;
        System.out.println("BaseCalculator Constructor Called -> Brand: " + this.brand);
    }
}

class SmartCalculator extends BaseCalculator implements Calculation {

    int version;


    SmartCalculator() {
        this("Unknown");
        System.out.println("SmartCalculator Default Constructor Called");
    }

    SmartCalculator(String brand) {
        super(brand);
        this.version = 1;
        System.out.println("SmartCalculator Constructor Called -> Version: " + this.version);
    }

    @Override
    public void add(int x) {
        System.out.println("Add 1 number: " + (x + 10));
    }

    @Override
    public void add(int x, int y) {
        System.out.println("Add 2 numbers: " + (x + y));
    }

    @Override
    public void add(int x, int y, int z) {
        System.out.println("Add 3 numbers: " + (x + y + z));
    }
}

interface Shape {

    void area();

    static void showCompany() {
        System.out.println("Shapes provided by: OpenAI Geometry Labs");
    }

    default void displayShapeType() {
        System.out.println("This is a shape: " + this.getClass().getSimpleName());
    }
}

class BaseShape {
    int sideOrRadius;

    BaseShape(int value) {
        this.sideOrRadius = value; // this keyword
        System.out.println("BaseShape Constructor -> value = " + this.sideOrRadius);
    }
}


class Circle extends BaseShape implements Shape {

    float pi;

    Circle(int radius) {
        super(radius);
        this.pi = 3.14f;
        System.out.println("Circle Constructor Called");
    }

    @Override
    public void area() {
        System.out.println("Circle Area = " + (pi * sideOrRadius * sideOrRadius));
    }
}

class Square extends BaseShape implements Shape {

    Square(int side) {
        super(side);
        System.out.println("Square Constructor Called");
    }

    @Override
    public void area() {
        System.out.println("Square Area = " + (sideOrRadius * sideOrRadius));
    }
}
