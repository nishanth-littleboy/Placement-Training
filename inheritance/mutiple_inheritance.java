package inheritance;
class Animal2{
	void eat() {
		System.out.println("Eating");
	}
}
class Dog1 extends Animal2{
	void bark() {
		System.out.println("Dog barks");
	}
}
class puppy extends Dog1{
	void weep() {
		System.out.println("puppy weeps");
	}
}
public class mutiple_inheritance {
	public static void main(String[] args) {
		puppy p=new puppy();
		p.eat();
		p.bark();
		p.weep();

	}

}