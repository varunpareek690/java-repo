# 0️⃣ मॉड्यूल 0: जावा का Bawaal Introduction ☕

Bhai, swagat hai! Tension na le, sab yaad aa jayega. Yeh pehla step hai. Hum samjhenge ki Java hai kya, iska scene kya hai, aur ye chalti kaise hai.

## Java Kya Hai, Yaar?

Soch, Java ek high-level, object-oriented programming language hai jisko **James Gosling** (respect! 🙏) aur unki team ne Sun Microsystems mein banaya tha. 1995 mein launch hui thi.

Iska sabse bada funda hai **"Write Once, Run Anywhere" (WORA)**. Matlab, ek baar code likh, aur woh har uss machine pe chalega jismein Java Virtual Machine (JVM) hai. Koi baar baar compile karne ka jhanjhat nahi.



## JDK vs JRE vs JVM ka Funda

Bhai, ye teen cheezein aisi hain jismein log hamesha confuse hote hain. Chal isko simple karte hain.

* **JVM (Java Virtual Machine):** Ye hai asli jaadugar. Ye ek virtual computer hai jo tere Java code ko (specifically, bytecode ko) machine code mein badalta hai taaki computer usko samajh sake. Har operating system (Windows, Mac, Linux) ka apna alag JVM hota hai. Yahi hai jo WORA ko possible banata hai.
* **JRE (Java Runtime Environment):** Isko samajh ki ye ek box hai jismein Java program chalane ke liye zaroori sab kuch hai. Ismein JVM + kuch important libraries (tools) hote hain. Agar tujhe sirf Java app chalana hai, code nahi likhna, toh bas JRE kaafi hai.
* **JDK (Java Development Kit):** Ye hai developers ka asli hathiyaar. Ismein JRE (matlab JVM + libraries) toh hai hi, saath mein code likhne, compile karne (`javac`), aur debug karne ke saare tools bhi hote hain.

**Simple bhasha mein: JDK = JRE + Development Tools, aur JRE = JVM + Libraries.**

```mermaid
graph TD
    A[Developers ke liye<br/>JDK (The Big Box)] --> B(End-users ke liye<br/>JRE);
    B --> C(Code chalane wala<br/>JVM);
    B --> D[Zaroori Libraries];
    A --> E[Extra Tools<br/>(e.g., javac compiler)];
```

## Tera Pehla "Hello, Duniya!" Program

Chal bhai, code likhte hain. Java mein saara code ek `class` ke andar hota hai. Program `main` method se shuru hota hai.

```java
// HelloWorld.java
public class HelloWorld {
    // Ye main method hai, program yahan se start hota hai.
    public static void main(String[] args) {
        // Yeh line screen pe text print karegi.
        System.out.println("Hello, Duniya! Phirse Java mein :)");
    }
}
```

### Kaise Chalayein?
1.  Terminal khol.
2.  `javac HelloWorld.java` likh ke code compile kar. Isse `HelloWorld.class` file banegi (ye bytecode hai).
3.  `java HelloWorld` likh ke program run kar.

Output aayega: `Hello, Duniya! Phirse Java mein :)`. Ho gaya bhai shuru! 🎉