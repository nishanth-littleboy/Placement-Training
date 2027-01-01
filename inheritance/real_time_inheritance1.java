package inheritance;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Student extends Person {
    int rollNo;
    String department;

    Student(String name, int age, int rollNo, String department) {
        super(name, age);
        this.rollNo = rollNo;
        this.department = department;
    }
}

class CollegeStudent extends Student {
    String collegeName;
    int year;

    CollegeStudent(String name, int age, int rollNo, String department, String collegeName, int year) {
        super(name, age, rollNo, department);
        this.collegeName = collegeName;
        this.year = year;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Department: " + department);
        System.out.println("College Name: " + collegeName);
        System.out.println("Year: " + year);
    }
}

public class real_time_inheritance1 {
    public static void main(String[] args) {
        CollegeStudent cs = new CollegeStudent("Bro1", 20, 101, "CSE", "ABC College", 2);
        cs.display();
    }
}