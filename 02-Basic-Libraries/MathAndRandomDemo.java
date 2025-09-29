package 02-Basic-Libraries;

    /**
 * Yeh class Math class ke useful functions aur random number generate karna dikhati hai.
 * Kahan use hoga: Games (dice roll, lottery number), scientific apps.
 */
public class MathAndRandomDemo {
    public static void main(String[] args) {
        System.out.println("--- Basic Math Functions ---");

        int a = -10;
        int b = 25;

        System.out.println("Max of " + a + " and " + b + " is: " + Math.max(a, b));
        System.out.println("Square root of " + b + " is: " + Math.sqrt(b));
        System.out.println("2 ki power 3 is: " + Math.pow(2, 3));
        System.out.println("Absolute value of " + a + " is: " + Math.abs(a)); // Negative sign hata deta hai

        System.out.println("\n--- Dice Roll Simulation ---");
        // Math.random() 0.0 se 0.999... tak ka double deta hai.
        // Isko 6 se multiply karne par, ye 0.0 se 5.999... tak dega.
        // Isko (int) mein convert karne par, ye 0 se 5 tak ka integer dega.
        // Aakhir mein +1 karne par, ye 1 se 6 tak ka number dega.
        int diceRoll = (int)(Math.random() * 6) + 1;

        System.out.println("Dice roll kiya... Number aaya: " + diceRoll);
        if (diceRoll == 6) {
            System.out.println("Bhai, sixer maar diya!");
        } else {
            System.out.println("Good roll!");
        }
    }


}
