# 2️⃣ मॉड्यूल 2: OOP ka Asli Funda (Classes & Objects) 🚗

Bhai, ye Java ki aatma hai - Object-Oriented Programming. Agar ye samajh gaya, toh sab makkhan hai.

## Class vs Object

Isko aise samajh:
* **Class:** Ye ek blueprint (naksha) hai. Jaise ek car ka design. Ismein likha hota hai ki car ka color kya hoga, model kya hoga, aur car kya kar sakti hai (chal sakti hai, ruk sakti hai).
* **Object:** Ye uss blueprint se bani hui asli cheez hai. Jaise ek laal rang ki Maruti Swift. Ye `Car` class ka ek object ya instance hai.



```java
// Yeh hai blueprint (Class)
public class Car {
    // Properties (data)
    String color;
    String model;

    // Behaviour (method)
    void drive() {
        System.out.println(model + " chal rahi hai!");
    }
}

// Yahan hum asli gaadi bana rahe hain (Object)
Car myCar = new Car(); // 'new' keyword se object banta hai
myCar.color = "Red";
myCar.model = "Maruti Swift";
myCar.drive(); // Output: Maruti Swift chal rahi hai!
```

## Constructor

Constructor ek special method hota hai jo object banate time automatically call hota hai. Iska naam class ke naam jaisa hi hota hai. Iska main kaam object ki properties ko shuruaati value dena hai.

```java
public class Student {
    String name;
    int rollNo;

    // Yeh hai constructor
    public Student(String studentName, int studentRollNo) {
        System.out.println("Student ka object ban raha hai...");
        name = studentName;
        rollNo = studentRollNo;
    }
}

// Constructor ko aise use karte hain
Student s1 = new Student("Ramesh", 101);
System.out.println("Naam: " + s1.name); // Output: Naam: Ramesh
```

## `this` Keyword

`this` ka matlab hai "iss object ka". Jab method ke parameter aur class ke variable ka naam same ho, toh computer confuse ho jaata hai. `this` keyword uss confusion ko door karta hai.

```java
public class Student {
    String name; // Instance variable

    public Student(String name) { // Local variable (parameter)
        // this.name ka matlab hai 'iss object ka name'
        // = name ka matlab hai 'parameter wala name'
        this.name = name;
    }
}
```