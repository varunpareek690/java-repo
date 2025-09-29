# 2️⃣ मॉड्यूल 2: Java ke Zaroori Hathiyaar 🛠️
Bhai, abhi tak humne jo code likha, woh ekdum static tha. Matlab, code mein jo likh diya, bas wahi print ho raha tha. Asli maza toh tab hai jab program user se baat kare, unse data le, aur uss data pe kuch kaam kare.

Is module mein hum Java ke kuch aise hi awesome tools seekhenge jo tere code ko zinda kar denge!
---
# User se Input Lena (`Scanner` Class)
Soch, tujhe ek calculator banana hai ya user ka naam pooch ke usse greet karna hai. Numbers aur naam toh user hi dega na? User se input lene ke liye hum Scanner class ka use karte hain. Ye java.util package mein rehti hai.

### Kahan Use Hoga?

- Interactive programs jaise Calculators, Games (player name, score input).
- User details lena (registration forms).
- Menu-driven programs (e.g., "Press 1 for Add, 2 for Subtract").

## Steps:

1. **Import karo**: Code ki sabse pehli line mein likho `import java.util.Scanner;`.
2. **Object banao**: main method ke andar, Scanner ka ek object banao.
```java
Scanner scanner = new Scanner(System.in);
```
Yahan `System.in` ka matlab hai ki hum keyboard se input le rahe hain.

3. **Input lo**: Scanner ke paas alag-alag type ka data lene ke liye alag-alag methods hain.

`nextInt() - Integer lene ke liye.

- `nextDouble()` - Double (decimal number) lene ke liye.
- `nextLine()` - Poori line lene ke liye (Enter dabane tak).

**Bhai, Ek Cheez Ka Dhyaan Rakh!** Ek common panga hota hai. Agar tu `nextInt()` ke turant baad `nextLine()` use karta hai, toh `nextLine()` skip ho jaata hai. Iska solution `UserInputDemo.java` file mein detail mein samjhaya hai.

# Numberon se Khelna (Math Class)
Java ne hamein ek Math class di hai jismein bahut saare useful mathematical functions hain. Iske liye kuch import karne ki zaroorat nahi hai, yeh pehle se available hai.

## Kahan Use Hoga?

- Games (random number se dice roll karna, distances calculate karna).

- Scientific or financial calculators (square root, powers, etc.).

- Data analysis.

- `Math.max(a, b)`: a aur b mein se bada number batata hai.

- `Math.sqrt(x)`: Number ka square root nikalta hai.

- `Math.pow(base, power)`: Power nikalta hai (jaise 2^3).

- `Math.random()`: 0.0 aur 1.0 ke beech mein ek random decimal number deta hai.
```java
double x = 25;
double root = Math.sqrt(x); // 5.0
System.out.println("25 ka square root hai: " + root);
```

# Text ke Saath Masti (String Methods)
Bhai, String sirf text store karne ke liye nahi hai. Iske paas bahut saari powerful methods hain jisse tu text ko manipulate kar sakta hai. Yeh har jagah kaam aati hai.

Kahan Use Hoga?

User input ko validate karna (e.g., check karna ki password khali toh nahi hai).

Data ko format karna (e.g., user ka naam capital letters mein show karna).

Strings ko compare karna (e.g., login system mein username check karna).

`length()`: String ki length batata hai.

`toUpperCase()`: Sab kuch capital letters mein kar deta hai.

`charAt(index)`: Diye gaye index pe kaunsa character hai, woh batata hai.

`equals(anotherString)`: Check karta hai ki do strings bilkul same hain ya nahi (Case-sensitive).

`substring(start, end)`: String ka ek chhota sa hissa nikal ke deta hai.
```java
String message = "Game on, bhai!";
System.out.println("UPPER: " + message.toUpperCase()); // GAME ON, BHAI!
```