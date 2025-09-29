# 4️⃣ मॉड्यूल 4: Pange aur Solutions (Exception Handling) 💣

Bhai, code likhte time galtiyan (errors) hoti hain. Program chalte time achanak crash ho jaaye, usko bolte hain **Exception**. Jaise zero se divide karna ya aisi file read karna jo hai hi nahi.

Exception handling ka matlab hai in pango ko gracefully handle karna taaki program band na ho.

## `try-catch` ka Funda

Hum uss code ko `try` block mein daalte hain jismein panga ho sakta hai. Agar panga hua, toh `catch` block usko pakad lega aur sambhal lega.

```java
try {
    // Risk wala code yahan likho
    int result = 10 / 0; // Yahan panga hoga (ArithmeticException)
    System.out.println("Result: " + result); // Yeh line nahi chalegi
} catch (ArithmeticException e) {
    // Panga aane pe kya karna hai, woh yahan likho
    System.out.println("Bhai, zero se divide nahi kar sakte!");
}

System.out.println("Program aage chalta rahega...");
```

## `finally`, `throw`, `throws`

* **`finally`:** Ye block hamesha chalega, chahe exception aaye ya na aaye. Ismein hum resource cleanup (jaise file band karna) ka code likhte hain.
* **`throw`:** Jaan-boojh kar exception fekne ke liye.
* **`throws`:** Method ke aage likhte hain yeh batane ke liye ki "bhai, ye method ek exception fek sakta hai, taiyaar rehna".