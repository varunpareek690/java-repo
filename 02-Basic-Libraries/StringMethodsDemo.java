package 02-Basic-Libraries;

/**
 * Yeh class String ke kuch zaroori methods ka istemaal dikhati hai.
 * Kahan use hoga: User input validation, data formatting, password checks.
 */
public class StringMethodsDemo {
    public static void main(String[] args) {
        String greeting = "  Hello, Dost!  ";

        System.out.println("Original String: '" + greeting + "'");
        System.out.println("Length: " + greeting.length());
        System.out.println("UPPERCASE: " + greeting.toUpperCase());
        System.out.println("Without extra spaces: '" + greeting.trim() + "'"); // Aage peeche ke space hatata hai

        // Substring - ek hissa nikalna
        // index 9 se shuru karke aakhir tak
        String sub = greeting.trim().substring(7);
        System.out.println("Substring from index 7: '" + sub + "'");

        // String comparison ka funda
        System.out.println("\n--- String Comparison ---");
        String pass1 = "password123";
        String pass2 = "Password123";
        
        // .equals() content check karta hai (case-sensitive)
        System.out.println("pass1 equals pass2? " + pass1.equals(pass2)); // false (kyunki 'P' capital hai)

        // .equalsIgnoreCase() content check karta hai, case ko ignore karke
        System.out.println("pass1 equals pass2 (ignore case)? " + pass1.equalsIgnoreCase(pass2)); // true

        // == vs .equals() - Most Important!
        // Hamesha strings compare karne ke liye .equals() use kar, bhai!
        // `==` reference check karta hai, .equals() content check karta hai.
        String pass3 = new String("password123");
        System.out.println("pass1 == pass3? " + (pass1 == pass3)); // false (kyunki 'new' ne alag object banaya hai)
        System.out.println("pass1.equals(pass3)? " + pass1.equals(pass3)); // true (content same hai)
    }
}

