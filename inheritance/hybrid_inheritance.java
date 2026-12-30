package inheritance;
class Animal{
	void eat() {
		System.out.println("This animal eats");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog barks");
	}
}
class Cat extends Animal{
	void meow() {
		System.out.println("cat can meow");
	}
}
class puppy extends Dog{
	void weep() {
		System.out.println("puppy weeps");
	}
}
public class hybrid_inheritance {

	public static void main(String[] args) {
		puppy p1=new puppy();
		p1.eat();
        p1.bark();
        p1.weep();
        Cat c1=new Cat();
        c1.eat();
        c1.meow();
	}

}