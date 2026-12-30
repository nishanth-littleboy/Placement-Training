package inheritance;

class Student {
	String name;
	int rollNo;

	Student(String name, int rollNo) {
		this.name = name;
		this.rollNo = rollNo;
	}
}

class Exam extends Student {
	int mark1;
	int mark2;
	int mark3;

	Exam(String name, int rollNo, int mark1, int mark2, int mark3) {
		super(name, rollNo);
		this.mark1 = mark1;
		this.mark2 = mark2;
		this.mark3 = mark3;
	}
}

class Result extends Exam {
	int total;
	double average;

	Result(String name, int rollNo, int mark1, int mark2, int mark3) {
		super(name, rollNo, mark1, mark2, mark3);
		this.total = mark1 + mark2 + mark3;
		this.average = this.total / 3.0;
	}

	void displayResult() {
		System.out.println("Name: " + name);
		System.out.println("Roll No: " + rollNo);
		System.out.println("Marks: " + mark1 + ", " + mark2 + ", " + mark3);
		System.out.println("Total: " + total);
		System.out.println("Average: " + average);
	}
}

public class multilevel_inheritance1{

	public static void main(String[] args) {
		Result r = new Result("Aarav", 101, 85, 90, 78);
		r.displayResult();
	}

}