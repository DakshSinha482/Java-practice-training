import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args)
    {
        List<Todo> todos = new ArrayList<>();
        todos.add(new Todo(1, "Finish Java Streams Assignment", false, "HIGH", LocalDate.now()));
        todos.add(new Todo(2, "Read Clean Code Book", true, "MEDIUM", LocalDate.now().plusDays(3)));
        todos.add(new Todo(3, "Workout at Gym", false, "LOW", LocalDate.now().plusDays(1)));
        todos.add(new Todo(4, "Submit Internship Report", true, "HIGH", LocalDate.now().minusDays(2)));
        todos.add(new Todo(5, "Prepare for Interview", false, "HIGH", LocalDate.now().plusDays(5)));
        todos.add(new Todo(6, "Buy Groceries", false, "MEDIUM", LocalDate.now()));
        todos.add(new Todo(7, "Pay Electricity Bill", true, "LOW", LocalDate.now().minusDays(1)));
        todos.add(new Todo(8, "Complete Spring Boot Project", false, "HIGH", LocalDate.now().plusDays(7)));
        todos.add(new Todo(9, "Call Project Mentor", true, "MEDIUM", LocalDate.now()));
        todos.add(new Todo(10, "Organize Study Notes", false, "LOW", LocalDate.now().plusDays(2)));

        System.out.println("Incomplete tasks: ");
        todos.stream()
                .filter(t -> !t.isCompleted())
                .forEach(System.out::println);
        System.out.println();
        System.out.println("Tasks with HIGH priority: ");
        todos.stream()
                .filter(t -> t.getPriority().equals("HIGH"))
                .forEach(System.out::println);
        System.out.println();
        System.out.println("Tasks due today: ");
        todos.stream()
                .filter(t -> t.getDueDate().equals(LocalDate.now()))
                .forEach(System.out::println);
        System.out.println();
        System.out.println("Tasks by due date: ");
        todos.stream()
                .sorted(Comparator.comparing(Todo::getDueDate))
                .forEach(System.out::println);
        List<String> priorityOrder = List.of("High","Medium","Low");
        System.out.println();
        System.out.println("Tasks by PriorityOrder: ");
        todos.stream()
                .sorted(Comparator.comparing(t -> priorityOrder.indexOf(t.getPriority())))
                .forEach(System.out::println);
        System.out.println();
        long completed = todos.stream()
                .filter(t -> t.isCompleted())
                .count();
        System.out.println("Completed taks: "+completed);
        System.out.println();
        long incompleted = todos.stream()
                .filter(t -> !t.isCompleted())
                .count();
        System.out.println("Incomplete taks: "+incompleted);
        System.out.println();
        boolean overdueTasks = todos.stream()
                .anyMatch(t -> t.getDueDate().isBefore(LocalDate.now())
                && !t.isCompleted());
        System.out.println("Overdue tasks: "+overdueTasks);
        System.out.println();
        boolean tasksCompleted = todos.stream()
                .allMatch(Todo::isCompleted);
        System.out.println("All tasks are complete: "+tasksCompleted);






    }
}
class Todo
{
    private int id;
    private String title;
    private boolean completed;
    private String priority;
    private LocalDate dueDate;

    public Todo(int id, String title, boolean completed, String priority, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.completed = completed;
        this.priority = priority;
        this.dueDate = dueDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + priority + " | " + completed + " | " + dueDate;
    }
}
