import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args)
    {
        Supplier<Integer> supplier  = () -> 4;
        System.out.println(supplier.get());
        Consumer<Student> consumer = (x) -> System.out.println(x);
        consumer.accept(new Student("Max",27));
        Function<Integer,Integer> function = (a) -> {
            int num = 1;
            for(int i = 1; i <= a; i++)
                num *= i;
            System.out.println("Factorial of "+a+": "+num);
            return num;
        };
        function.apply(7);
        Predicate<Integer> predicate = (a) -> a <30;
        System.out.println(predicate.test(24));

    }
}
class Student
{
    String name;
    int age;

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}