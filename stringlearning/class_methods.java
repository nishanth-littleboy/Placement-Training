package stringlearning;

class Car {
    String colour = "Black";
    int speed = 0;

    void accelerate() {
        speed = speed + 20;
    }

    void brake() {
        speed = 0;
    }

    void display() {
        System.out.println("Colour:" + colour);
        System.out.println("Speed:" + speed);
    }
}

public class class_methods {
    public static void main(String[] args) {
        Car c = new Car();
        c.accelerate();
        c.display();
        c.brake();
        c.display();
    }
}