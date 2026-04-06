
class Employee {
    String name = "Sam dao";
    int age = 23;
    int salary = 30000;
}

class Department extends Employee {
    String dept = "IT";
}

public class Inheritance {
    public static void main(String[] args) {
        Department d = new Department();

        System.out.println("Name: " + d.name);
        System.out.println("Age: " + d.age);
        System.out.println("Salary: " + d.salary);
        System.out.println("Department: " + d.dept);
    }
}