# 1️⃣ मॉड्यूल 1: Code ka Masala (Basics & Control Flow) 🚦

Bhai, ab jab "Hello World" ho gaya hai, toh chalo code ke asli masale seekhte hain: variables, data types, aur loops.

## Variables aur Data Types

**Variable** ek dabba (container) hai jismein data store hota hai. Java mein, har dabbe ka type batana padta hai.

Java mein 2 type ke data hote hain:

**1. Primitive Types:** Ye 8 basic types hain jo language mein pehle se hain.
* `int`, `long`, `short`, `byte` (poore numbers ke liye)
* `double`, `float` (decimal waale numbers ke liye)
* `char` (ek single character ke liye, jaise 'A')
* `boolean` (bas `true` ya `false`)

```java
int age = 21;
double salary = 50000.50;
char grade = 'A';
boolean isPass = true;
```

**2. Reference Types (Non-Primitive):** Ye objects ko refer karte hain. Inka koi fixed size nahi hota. `String`, `Array`, aur jo bhi class tu banayega, woh sab reference types hain.

```java
String name = "Raju Bhai";
```

## Control Flow (Code ka Flow Control Karna)

Ye statements decide karte hain ki code ka kaunsa part kab chalega.

### `if-else`
Condition ke basis pe code chalane ke liye. Agar ye, toh woh.

```java
int marks = 75;
if (marks > 90) {
    System.out.println("Bhai, top kar gaya!");
} else if (marks > 60) {
    System.out.println("Theek hai, pass ho gaya.");
} else {
    System.out.println("Agli baar phodenge!");
}
```

### Loops (Ek hi kaam baar baar)

**`for` loop:** Jab tujhe pata ho ki code kitni baar chalana hai.

```java
// 1 se 5 tak ginti print karega
for (int i = 1; i <= 5; i++) {
    System.out.println("Chakkar number: " + i);
}
```

**`while` loop:** Jab tak condition `true` hai, tab tak chalate raho.

```java
int i = 1;
while (i <= 3) {
    System.out.println("Push-up number: " + i);
    i++; // Isko bhulna mat, warna infinite loop ho jayega!
}
```