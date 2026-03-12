import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
public class Main {
    public static void main(String[] args) {
        Student s1=new Student(1,490,"sakshi");
        Student s2=new Student(2,390,"Neha");
        Student s3=new Student(3,280,"Rounak");
        Student s4=new Student(4,480,"Jyoti");
        Student s5=new Student(5,370,"Aryan");
        Student s6=new Student(6,450,"Tanish");

        ArrayList<Student> list = new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        list.add(s5);
        list.add(s6);

        System.out.println("Students with a in their name: ");
        list.stream()
                .filter(x -> x.getName().contains("a"))
                .map(y -> y.getName())
                .forEach(System.out::println);
        System.out.println("Number of students with marks greater than 350: "+list.stream()
                .filter(x -> x.getMarks() > 350)
                .count());
       list.stream().findFirst().map(x -> x.getMarks()).ifPresent(System.out::println);


    }
}
class Student
{
    int id, marks;
    String name;

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", marks=" + marks +
                ", name='" + name + '\'' +
                '}';
    }

    public Student(int id, int marks, String name) {
        this.id = id;
        this.marks = marks;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}