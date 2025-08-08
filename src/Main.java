import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        //Filter Even Numbers from a list
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);
        List<Integer> evenNumbers = numbers.stream().filter(n->n%2==0).collect(Collectors.toList());
        System.out.println(evenNumbers);}

    //Find names of developers from a list of employees
    {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "Developer"),
                new Employee("Bob", "Manager"),
                new Employee("Charlie", "Developer"),
                new Employee("David", "Designer")
        );
        List<String> developers = employees.stream().filter(e -> e.getRole().equals("Developer")).map(Employee::getName).collect(Collectors.toList());

    }
//Count words starting with A
{
    List<String> words = Arrays.asList("Apple", "Ball", "Ant", "Bat");
    long count = words.stream().filter(w -> w.startsWith("A")).count();
    System.out.println(count);
}

//Remove duplicates from list
{
    List<Integer>list = Arrays.asList(1,2,2,3,3,3,4);
    List<Integer>unique = list.stream().distinct().collect(Collectors.toList());
}


//Sort Employees by Salary
{
    List<Employee> employees = Arrays.asList(
            new Employee("Alice", 75000),
            new Employee("Bob", 50000),
            new Employee("Charlie", 60000)
    );

    List<Employee> sorted = employees.stream().sorted(Comparator.comparing(Employee::getSalary)).collect(Collectors.toList());
    sorted.forEach(e -> System.out.println(e.getName() + ": " + e.getSalary()));

}
}