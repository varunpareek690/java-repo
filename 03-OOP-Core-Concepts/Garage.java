/**
 * Yeh class Car objects banane aur use karne ke liye hai.
 */
public class Garage {
    public static void main(String[] args) {
        System.out.println("Apna garage kholte hain!");

        // Car class ka ek object banate hain.
        // Jaise hi 'new Car(...)' likha, Car class ka constructor call hoga.
        Car myWagonR = new Car("WagonR", "White");

        // Doosra object
        Car myThar = new Car("Thar", "Black");

        System.out.println("\nChalo gaadiyan chalate hain...");

        // Methods call karte hain
        myWagonR.accelerate();
        myThar.accelerate();
        myThar.accelerate(); // Thar ko aur tez bhagate hain
        myWagonR.brake();
    }
}