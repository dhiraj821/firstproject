import java.io.*;
class Employee implements Serializable {
    int id;
    String name;
    double salary;
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
public class oopslab13 {
    public static void main(String[] args) {
        try {
            ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream("employee.dat"));
            Employee e1 = new Employee(101, "Amit", 30000);
            Employee e2 = new Employee(102, "Rahul", 40000);
            out.writeObject(e1);
            out.writeObject(e2);
            out.close();
            System.out.println("Employee records saved.");
            ObjectInputStream in =
                new ObjectInputStream(
                    new FileInputStream("employee.dat"));
            System.out.println("\nEmployee Details:");
            Employee emp1 = (Employee) in.readObject();
            emp1.display();
            System.out.println();
            Employee emp2 = (Employee) in.readObject();
            emp2.display();
            in.close();
        }
        catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}