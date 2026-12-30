package inheritance;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Employee extends Person {
    int employeeid;
    double salary;

    Employee(String name, int age, int employeeid, double salary) {
        super(name, age);
        this.employeeid = employeeid;
        this.salary = salary;
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, int age, int employeeid, double salary, String department) {
        super(name, age, employeeid, salary);
        this.department = department;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeid);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }
}

public class real_time_inheritances {
    public static void main(String[] args) {
        Manager m = new Manager("Bro1", 24, 987, 56000.0, "Engineering");
        m.display();
    }
}