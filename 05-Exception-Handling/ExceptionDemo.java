public class ExceptionDemo {
    public static void main(String[] args) {
        handleDivision();
        System.out.println("Main method abhi bhi zinda hai!");
    }

    public static void handleDivision() {
        int[] numbers = {10, 20, 30};
        try {
            System.out.println("Chalo divide karte hain...");
            //int result = numbers[1] / 0; // Yahan panga hoga
             int result = numbers[5]; // Yahan bhi panga hoga (ArrayIndexOutOfBounds)
            System.out.println("Result is: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Ek panga hua: Bhai, zero se divide mat kar!");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ek panga hua: Bhai, array mein utne element nahi hain!");
        } finally {
            System.out.println("Ye 'finally' block hai. Main toh hamesha chalunga.");
        }
        System.out.println("handleDivision method khatam.");
    }
}