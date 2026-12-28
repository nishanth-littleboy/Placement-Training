package stringlearning;

class StudentInfo {
    int id;
    String name;
    int marks;

    StudentInfo() {
        id = 0;
        name = "Unknown";
        marks = 0;
    }

    StudentInfo(int id, String name) {
        this.id = id;
        this.name = name;
        this.marks = 0;
    }

    StudentInfo(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println();
    }
}

public class method_overloading1 {
    public static void main(String[] args) {
        StudentInfo s1 = new StudentInfo();
        StudentInfo s2 = new StudentInfo(102, "Anu");
        StudentInfo s3 = new StudentInfo(101, "Abi", 85);

        s1.display();
        s2.display();
        s3.display();
    }
}