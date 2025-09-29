public class EncapsulationStudentDemo {
    // 1. Data ko private banaya. Ab koi bhi class isse direct access nahi kar sakti.
    private String name;
    private int age;

    // 3. Public Getter: Bahar ki duniya ko 'name' ki value batane ke liye.
    public String getName() {
        return this.name;
    }

    // 2. Public Setter: Bahar ki duniya se 'name' ki value set karwane ke liye.
    // Yahan hum control laga sakte hain.
    public void setName(String name) {
        // Validation: Naam khali ya null nahi hona chahiye.
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Bhai, naam toh daal de!");
        }
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        // Validation: Age 0 se kam nahi ho sakti.
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Negative age? Kya mazak hai bhai!");
        }
    }
}