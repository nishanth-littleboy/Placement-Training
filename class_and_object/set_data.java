package class_and_object;

class Student{
	private int rollNo;
	private String name;
	public void setData(int r, String n) {
		rollNo=r;
		name=n;
	}
	public void display() {
		System.out.println("rollNo:" + rollNo);
		System.out.println("Name :" + name);
	}
}

public class set_data {

	public static void main(String[] args) {
		Student s =new Student();
		s.setData(101, "Abi");
		s.display();
	}

}
