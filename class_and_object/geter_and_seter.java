package class_and_object;

class Student2{
	private int age;
	public void  SetAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
}
public class geter_and_seter {

	public static void main(String[] args) {
		Student2 s = new Student2();
		s.SetAge(24);
		System.out.println(s.getAge());
	}

}
