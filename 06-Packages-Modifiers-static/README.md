### Module 4: README File

```markdown:Packages, Modifiers & `static`:04-Packages-Modifiers-Static/README.md```
# 4️⃣ मॉड्यूल 4: Code ka Pehredaar (Packages, Modifiers & `static`) 🚦

Bhai, ab tak hum ek hi file mein saara code likh rahe the. Lekin jab project bada hota hai, toh saare code ko ek jagah rakhna "khichdi" banane jaisa hai. Is module mein hum seekhenge ki code ko organize, structure, aur secure kaise karte hain.

## Packages (Code ke Alag-Alag Folder) 📦

**Funda Kya Hai?**
Package aam folders jaise hi hain jo related classes aur interfaces ko ek saath group karte hain. Jaise tum apne computer mein gaano ke liye alag folder aur movies ke liye alag folder banate ho, waise hi hum Java mein classes ke liye packages banate hain.

**Kyun Zaroori Hai?**
* **Organisation:** Code saaf-suthra aur organized rehta hai. `com.ecommerce.products` package mein saari product related classes hongi.
* **Name Conflicts se Bachao:** Maan lo, do alag-alag developers ne `Date` naam ki class bana di. Agar woh alag-alag packages (`com.rahul.Date` aur `com.amit.Date`) mein hain, toh koi conflict nahi hoga.
* **Access Control:** Packages se tum ye bhi control kar sakte ho ki kaunsi class kahan se access ho sakti hai.

**Kaise Banayein?**
Har Java file ke sabse upar, pehli line mein likho:
```java
package com.company.project.utils;
```

## Access Modifiers (Kaun Kahan Aa Sakta Hai?) 💂
Access Modifiers yeh batate hain ki ek class, variable, ya method ko kaun-kaun access kar sakta hai. Java mein 4 type ke modifiers hain:

`public`: **Sabke Liye Khula**. Kahin se bhi, kisi bhi package se access ho sakta hai.

`private`: **Mera Personal Maal**. Sirf usi class ke andar access ho sakta hai jismein use banaya gaya hai. Koi bahar wala use chhed nahi sakta. (Encapsulation ka asli hero yahi hai).

`protected`: **Family & Friends Only**. Ussi package ke andar access ho sakta hai, aur agar koi class doosre package mein hai par isko inherit (extend) karti hai, toh woh bhi access kar sakti hai.

`default` **(ya package-private)**: Mohalle Tak Theek Hai. Agar tum koi modifier nahi likhte, toh woh default hota hai. Yeh sirf apne hi package ke andar access ho sakta hai. Package ke bahar se no entry.


| Modifier    | Same Class | Same Package | Subclass (Other Pkg) | Other Package (World) |
| :---------- | :--------: | :----------: | :------------------: | :-------------------: |
| `public`    |     ✅     |      ✅      |          ✅          |           ✅          |
| `protected` |     ✅     |      ✅      |          ✅          |           ❌          |
| `default`   |     ✅     |      ✅      |          ❌          |           ❌          |
| `private`   |     ✅     |      ❌      |          ❌          |           ❌          |

---
---



`static` **Keyword (Class ka Maal, Object ka Nahi)** 🏢
### Funda Kya Hai?
Yeh interview ka hot topic hai. Abhi tak humne jitne bhi variables banaye (`name`, `age`, etc.), woh har object ke liye alag-alag hote the (meri car ka color alag, teri car ka color alag).

Lekin `static` cheezein object se nahi, balki poori class se judi hoti hain. Inki ek hi copy hoti hai jo saare objects share karte hain.

**Best Analogy: College**

- **Non-static (Instance) variable**: Har student ka `rollNumber` aur `name` alag-alag hota hai. Yeh har object (student) ki apni property hai.
- `static` variable: `collegeName` sabhi students ke liye same hai. Agar college ka naam badla, toh sabhi students ke liye badlega. Isko har student object ke andar store karne ka koi sense nahi hai. Isliye collegeName ek static variable hoga.

**`static method`**: Ek aisa method jo bina class ka object banaye direct class ke naam se call ho sakta hai. Jaise `Math.random()`. Math class ka object nahi banate na? static methods sirf static variables ko hi access kar sakte hain.

`public static void main(String[] args)` **ka Matlab:**

`public`: Taki JVM isko kahin se bhi call kar sake.

`static`: Taki JVM ko program chalane ke liye main class ka object na banana pade. Woh direct ClassName.main() call kar sakta hai.

`void`: main method JVM ko kuch return nahi karta.

Code Dekh Bhai:
```java
public class Student {
    // Non-static (har student ka apna hoga)
    String name;
    
    // Static (sab students ke liye same)
    static String collegeName = "IIT Bombay";

    // Static method
    public static void showCollegeName() {
        System.out.println("College: " + collegeName);
    }
}

// Main method mein:
Student s1 = new Student();
s1.name = "Raju";

Student s2 = new Student();
s2.name = "Pappu";

// Static variable ko class ke naam se access karna best practice hai
System.out.println(Student.collegeName); // IIT Bombay

// Static method ko bhi class ke naam se call karo
Student.showCollegeName();
```