package 02-Basic-Libraries;

import java.util.Scanner; // Step 1: Scanner ko import karna zaroori hai
/**
 * Yeh class user se alag-alag type ka input lena sikhati hai.
 * Kahan use hoga: Calculator, user registration, interactive menus.
 */
public class UserInputDemo {
    public static void main(String[] args) {
        // Step 2: Scanner ka object banate hain keyboard se input lene ke liye
        Scanner scanner = new Scanner(System.in);

        // String input (poori line)
        System.out.print("Bhai, apna poora naam bata: ");
        String fullName = scanner.nextLine();

        // Integer input
        System.out.print("Teri age kya hai? ");
        int age = scanner.nextInt();

        // Double input
        System.out.print("Pocket money kitni milti hai? (e.g., 500.50) ");
        double pocketMoney = scanner.nextDouble();

        // Yahan panga hota hai!
        // Jab hum nextInt() ya nextDouble() use karte hain, toh hum number enter karke 'Enter' key dabate hain.
        // Woh number toh 'age' ya 'pocketMoney' mein chala jaata hai, lekin woh 'Enter' (newline character)
        // input buffer mein reh jaata hai.
        // Agla nextLine() uss bache hue 'Enter' ko padh leta hai aur sochta hai ki user ne khali input diya hai.
        // Isliye, hum ek extra scanner.nextLine() call karte hain uss bache hue 'Enter' ko saaf karne ke liye.
        scanner.nextLine(); // Yeh line panga solve karti hai!

        System.out.print("Tera favourite dialogue kya hai? ");
        String dialogue = scanner.nextLine();

        System.out.println("\n--- Teri Details ---");
        System.out.println("Naam: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Pocket Money: " + pocketMoney);
        System.out.println("Favourite Dialogue: '" + dialogue + "'");

        // Scanner ko close karna ek acchi practice hai
        scanner.close();
    }

}
