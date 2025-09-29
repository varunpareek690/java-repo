/**
 * Car class ek car ka blueprint hai.
 */
public class Car {
    // Properties / Fields
    String model;
    String color;
    int speed;

    /**
     * Constructor for the Car class.
     * Jab bhi Car ka naya object banega, ye method chalega.
     */
    public Car(String model, String color) {
        System.out.println(model + " gaadi ban gayi hai!");
        this.model = model;
        this.color = color;
        this.speed = 0; // Shuru mein speed 0 hoti hai
    }

    // Behaviours / Methods
    void accelerate() {
        this.speed += 10;
        System.out.println(this.model + " ki speed ab " + this.speed + " km/h hai.");
    }

    void brake() {
        this.speed -= 5;
        System.out.println(this.model + " ne brake lagayi. Speed ab " + this.speed + " km/h hai.");
    }
}