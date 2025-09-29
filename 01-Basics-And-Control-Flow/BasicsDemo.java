public class BasicsDemo {
    public static void main(String[] args) {
        // Primitive Types
        int score = 95;
        double percentage = 95.5;
        char section = 'B';
        boolean isTopper = true;

        System.out.println("Score: " + score);
        System.out.println("Percentage: " + percentage);
        System.out.println("Is Topper? " + isTopper);

        // Reference Type
        String friendName = "Munna Bhai";
        System.out.println("Dost ka naam: " + friendName);

        System.out.println("\n--- Control Flow Demo ---");

        // if-else
        if (isTopper) {
            System.out.println(friendName + " is a topper!");
        } else {
            System.out.println(friendName + " is a good student.");
        }

        // for loop
        System.out.println("\nPrinting table of 5:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }
    }
}