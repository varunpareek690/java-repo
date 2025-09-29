package 04-OOP-Pillars-In-Depth;


public class EncapsulationSchoolDemo {
    public static void main(String[] args) {
        Student s1 = new Student();

        // Hum s1.name = "Raju" direct nahi likh sakte, kyunki 'name' private hai.
        // Yeh line error degi: s1.name = "Raju";

        // Data set karne ka sahi tareeka: Setter method ka use karo
        s1.setName("Raju Bhai");
        s1.setAge(25);

        // Galat data set karne ki koshish
        System.out.println("Galat age set karne ki koshish...");
        s1.setAge(-5); // Yahan validation kaam karega aur error message aayega.

        // Data access karne ka sahi tareeka: Getter method ka use karo
        System.out.println("\n--- Student Details ---");
        System.out.println("Naam: " + s1.getName());
        System.out.println("Age: " + s1.getAge());
    }
}