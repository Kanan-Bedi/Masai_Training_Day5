public class Employee {
    private String name;
    private String role;
    private int salary;

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Employee(String name, String role){
        this.name = name;
        this.role = role;

    }

    public Employee(String name, int salary){
        this.name = name;
        this.salary = salary;
    }
}
