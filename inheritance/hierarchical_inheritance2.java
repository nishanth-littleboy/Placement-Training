package inheritance;

class Person {
	String name;
	int age;

	void displayPersonInfo() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}
}

class Student extends Person {
	int rollNo;

	void displayStudentDetails() {
		displayPersonInfo();
		System.out.println("Roll No: " + rollNo);
	}
}

class Teacher extends Person {
	String subject;

	void displayTeacherDetails() {
		displayPersonInfo();
		System.out.println("Subject: " + subject);
	}
}

public class hierarchical_inheritance2{

	public static void main(String[] args) {
		Student s = new Student();
		s.name = "Meera";
		s.age = 16;
		s.rollNo = 24;

		Teacher t = new Teacher();
		t.name = "Mr. Nair";
		t.age = 42;
		t.subject = "Mathematics";

		System.out.println("--- Student ---");
		s.displayStudentDetails();

		System.out.println("--- Teacher ---");
		t.displayTeacherDetails();
	}

}