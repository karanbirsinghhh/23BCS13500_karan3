import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " - " + name + " - ₹" + salary;
    }
}

class Student {
    String name;
    int marks;
    String course;

    Student(String name, int marks, String course) {
        this.name = name;
        this.marks = marks;
        this.course = course;
    }

    public String toString() {
        return name + " - " + course + " - " + marks;
    }
}

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return id + " - " + name + " - ₹" + price;
    }
}

public class LambdaStreamDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Sort Employee Objects (Lambda)");
            System.out.println("2. Filter & Sort Students (Streams)");
            System.out.println("3. Stream Operations on Product Dataset");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    partA();
                    break;
                case 2:
                    partB();
                    break;
                case 3:
                    partC();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }

    // ✅ Part A: Sorting Employee Objects Using Lambda
    public static void partA() {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Karan", 50000),
                new Employee(2, "Riya", 70000),
                new Employee(3, "Amit", 45000)
        );

        System.out.println("\nBefore Sorting:");
        employees.forEach(System.out::println);

        // Sort by Salary
        employees.sort((e1, e2) -> Double.compare(e1.salary, e2.salary));
        System.out.println("\nSorted by Salary:");
        employees.forEach(System.out::println);

        // Sort by Name
        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));
        System.out.println("\nSorted by Name:");
        employees.forEach(System.out::println);
    }

    // ✅ Part B: Filtering & Sorting Students Using Streams
    public static void partB() {
        List<Student> students = Arrays.asList(
                new Student("Karan", 85, "CSE"),
                new Student("Riya", 92, "ECE"),
                new Student("Amit", 78, "CSE"),
                new Student("Neha", 88, "IT")
        );

        System.out.println("\nStudents with Marks > 80 (Sorted by Marks Desc):");

        students.stream()
                .filter(s -> s.marks > 80)
                .sorted((s1, s2) -> s2.marks - s1.marks)
                .forEach(System.out::println);
    }

    // ✅ Part C: Stream Operations on Product Dataset
    public static void partC() {
        List<Product> products = Arrays.asList(
                new Product(1, "Laptop", 80000),
                new Product(2, "Phone", 40000),
                new Product(3, "Tablet", 25000),
                new Product(4, "Headphones", 5000),
                new Product(5, "Monitor", 15000)
        );

        // Filter expensive products
        System.out.println("\nProducts above ₹20000:");
        products.stream()
                .filter(p -> p.price > 20000)
                .forEach(System.out::println);

        // Sort by price
        System.out.println("\nProducts sorted by Price:");
        products.stream()
                .sorted(Comparator.comparingDouble(p -> p.price))
                .forEach(System.out::println);

        // Average price
        double avgPrice = products.stream()
                .mapToDouble(p -> p.price)
                .average()
                .orElse(0);
        System.out.println("\nAverage Product Price: ₹" + avgPrice);

        // List of names
        List<String> names = products.stream()
                .map(p -> p.name)
                .collect(Collectors.toList());
        System.out.println("Product Names: " + names);
    }
}
