package class_and_object;

class Mobile5 {
	private String brand;
	private String model;
	private double price;

	public void setBrand(String brand) {
		this.brand = brand;
	}
	// getter for brand
	public String getBrand() {
		return brand;
	}

	// setter for model
	public void setModel(String model) {
		this.model = model;
	}

	public String getModel() {
		return model;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public double getPrice() {
		return price;
	}
}

public class mobile {

	public static void main(String[] args) {
		Mobile5 m = new Mobile5();
		m.setBrand("Samsung");
		m.setModel("S25FE");
		m.setPrice(50000);
		System.out.println("Brand: " + m.getBrand());
		System.out.println("Model: " + m.getModel());
		System.out.println("Price: " + m.getPrice());
	}
}