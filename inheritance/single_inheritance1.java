package inheritance;

class Vehicle {
	String brand;
	int speed;

	void start() {
		System.out.println("Vehicle is starting");
	}
}

class Car extends Vehicle {
	String model;

	void displayCarDetails() {
		System.out.println("Brand: " + brand);
		System.out.println("Model: " + model);
		System.out.println("Speed: " + speed + " km/h");
	}
}

public class single_inheritance1 {

	public static void main(String[] args) {
		Car c = new Car();
		c.brand = "Toyota";
		c.model = "Corolla";
		c.speed = 120;

		c.start();
		c.displayCarDetails();
	}

}