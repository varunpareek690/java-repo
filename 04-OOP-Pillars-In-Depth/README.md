# 3️⃣ मॉड्यूल 3: OOP ke Chaar Stambh (The 4 Pillars) 🏛️

Bhai, OOP chaar pillars pe khada hai. Inko samajh liya toh life jhingalala.

### 1. Inheritance (Virasat) 👨‍👦
Ek class doosri class ki properties aur methods ko inherit (apna) sakti hai. Isse code reuse hota hai.
* Jo class inherit karti hai, usko **child class** (subclass) kehte hain.
* Jiski properties inherit hoti hain, usko **parent class** (superclass) kehte hain.
* Hum `extends` keyword use karte hain.

`class Motorcycle extends Vehicle { ... }`


## Kyun Zaroori Hai?

- Code Reusability: Ek baar code likho, aur usko alag-alag child classes mein use karo. Baar-baar likhne ka jhanjhat khatam.
- Better Organisation: Real-world relationships ko code mein map karna aasan ho jaata hai
```mermaid
graph TD
    A[Animal] --> B[Dog];
    A --> C[Cat];
```

## Code dekh bhai
```java
// Parent class
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Child class 'Dog' ne 'Animal' ko extend kiya
class Dog extends Animal {
    void bark() {
        System.out.println("Woof woof!");
    }
}
```
---
### 2. Polymorphism (Ek, Roop Anek) 🎭
Polymorphism ka matlab hai "many forms". Ek hi cheez alag-alag situation mein alag-alag behave kar sakti hai.
* **Method Overloading (Compile-time):** Ek hi class mein same naam ke multiple methods, but unke parameters alag-alag hote hain (ya toh number of parameters ya type of parameters).
* **Method Overriding (Run-time):** Child class apne parent class ke method ko apni khud ki definition de sakti hai.

## Funda Kya Hai?
Polymorphism = Poly (matlab "many") + Morphism (matlab "forms"). Ek hi cheez alag-alag situation mein alag-alag behave kar sakti hai. Iske do main types hain:

A) Method Overriding (Run-time Polymorphism):
Jab child class apne parent class ke kisi method se khush nahi hoti, toh woh usse override karke apni khud ki definition de deti hai. Method ka naam, parameters, sab same rehta hai, bas body badal jaati hai.

B) Method Overloading (Compile-time Polymorphism):
Ek hi class ke andar, ek hi naam ke kai methods ho sakte hain, bas unke parameters alag hone chahiye (ya toh parameters ka number alag ho, ya unka type alag ho).

## Kyun Zaroori Hai?

- Flexibility: Ek hi action alag-alag objects ke liye alag-alag tarike se perform ho sakta hai.
- Cleaner Code: Overloading se alag-alag naam ke methods banane se bach jaate hain (jaise `addTwoNumbers`, `addThreeNumbers` ki jagah ek hi `add` method).

## Code dekh bhai

```java
// Method Overriding
class Animal {
    void makeSound() { System.out.println("Animal sound"); }
}

class Cat extends Animal {
    @Override // Good practice hai
    void makeSound() { System.out.println("Meow!"); }
}

// Method Overloading
class Adder {
    int add(int a, int b) { return a + b; }
    double add(double a, double b) { return a + b; }
}
```

### 3. Encapsulation (Capsule mein Band) 💊
Data (variables) aur uss data pe kaam karne wale code (methods) ko ek saath ek hi unit (class) mein baandh dena. Isse data hide hota hai aur direct access se bachta hai. Hum variables ko `private` banate hain aur unhe access karne ke liye `public` getter aur setter methods banate hain.

**Funda Kya Hai?**
Encapsulation ka seedha sa matlab hai data (variables) aur uss data par kaam karne waale code (methods) ko ek saath ek "capsule" (matlab class) mein band kar dena. Iska sabse bada rule hai: **data ko direct access se bachao**. Hum variables ko `private` banate hain taaki koi bahar se unhe direct na chhed sake, aur unhe access karne ya badalne ke liye `public` methods (Getters aur Setters) banate hain.



**Kyun Zaroori Hai?**
* **Security:** Tera data safe rehta hai. Koi bhi aake galat value set nahi kar sakta (jaise age ko negative nahi kar sakta).
* **Control:** Data kaise set hoga, iska poora control tere paas rehta hai. Tu setters ke andar validation laga sakta hai.
* **Flexibility:** Future mein agar kuch internal logic badalna ho, toh bas class ke andar badalna padega, bahar ka code nahi tootega.

**Code Dekh Bhai:**
```java
public class Student {
    // Data ko private kar diya, ab direct access band!
    private String name;

    // Data ko bahar bhejne ke liye public getter
    public String getName() {
        return name;
    }

    // Data set karne ke liye public setter with validation
    public void setName(String name) {
        if (!name.isEmpty()) { // Validation: Naam khali nahi hona chahiye
            this.name = name;
        }
    }
}
```
---







### 4. Abstraction (Bas Kaam ki Baat) 👻
User ko bas zaroori cheezein dikhana aur internal details chhupa lena. Jaise car chalate waqt tum bas steering, gear aur accelerator use karte ho, engine ke andar kya ho raha hai, usse matlab nahi. Ye `abstract` classes aur `interfaces` se achieve hota hai.


### Funda Kya Hai?
Abstraction ka matlab hai user ko sirf zaroori cheezein dikhana aur internal complexity (piche ki kahani) ko chhupa lena. Jaise TV remote mein, tum bas volume button dabate ho, piche IC mein kya signal ja raha hai, usse tumhe matlab nahi. Java mein yeh abstract classes aur interfaces se achieve hota hai.

`abstract` class ek aisi class hai jiska object nahi banaya ja sakta. Isko inherit karna hi padta hai. Ismein abstract methods ho sakte hain jinki body nahi hoti; unhe child class ko define karna hi padta hai.

Kyun Zaroori Hai?

- **Simplicity**: User ke liye cheezein aasan ho jaati hain.
- **Security**: Internal implementation details chhipi rehti hain.

## Code Dekh Bhai:
```java
// Abstract class
abstract class Vehicle {
    // Abstract method (body nahi hai)
    // Child class ko isse define karna hi padega
    abstract void start();
    
    // Concrete method (body hai)
    void stop() {
        System.out.println("Vehicle stopped.");
    }
}

class Car extends Vehicle {
    // Abstract method ko yahan define karna zaroori hai
    void start() {
        System.out.println("Car started with a key.");
    }
}
```