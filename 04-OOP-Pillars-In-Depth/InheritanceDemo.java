// Parent Class (Superclass)
class Vehicle {
    String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    void honk() {
        System.out.println("Beep beep!");
    }
}

// Child Class (Subclass)
class Car extends Vehicle {
    String modelName;

    public Car(String brand, String model) {
        super(brand); // Parent class ke constructor ko call karta hai
        this.modelName = model;
    }

    // Method Overriding
    @Override
    void honk() {
        System.out.println("Po po! " + modelName + " ka horn.");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Car myCar = new Car("Ford", "Mustang");
        myCar.honk(); // Child class ka method call hoga
        System.out.println("Brand: " + myCar.brand); // Parent se property aayi
    }
}