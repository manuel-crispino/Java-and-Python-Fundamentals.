# Ex01: `ft_censor_vowels` — Efficient String Construction with `StringBuilder`

## 🎯 Purpose & Goal

### Purpose
Implement a string transformation utility in Java that replaces all lowercase and uppercase vowels (`a, e, i, o, u, A, E, I, O, U`) with `'*'` while keeping all other characters unchanged.

### Goal (What You Learn)
* **Mutable vs. Immutable Strings:** Understand why Java `String` objects are immutable and how `StringBuilder` avoids O(n²) heap allocations inside loops.
* **Null Safety:** Handle `null` inputs gracefully by returning an empty string `""` instead of throwing a `NullPointerException`.
* **Modular Package Design:** Separate the entry point (`Main.java`) from reusable utility logic (`utils/Mylib.java`).
* **Automated Validation:** Verify behavior and edge cases using Java's `assert` keyword (`-ea`).

---

## 🛠️ Specifications & Constraints

* **Entry Point:** `Main.java`
* **Utility Class:** `utils/Mylib.java`
* **Method Signature:**
  ```java
  public static String ftCensorVowels(String str)
  ```
* **Allowed Methods:**
  * `String.length()`, `String.charAt()`
  * `new StringBuilder()`, `StringBuilder.append()`, `StringBuilder.toString()`

### Rules
1. Return a new `String` where every vowel (`a, e, i, o, u, A, E, I, O, U`) is replaced with `'*'`.
2. Use `StringBuilder` to build the output string efficiently.
3. If `str == null`, return `""`.

---

## 📂 Project Structure

```text
base/01/java/
├── Main.java          # Entry point with assert self-validation tests
├── README.md          # Documentation
└── utils/
    └── Mylib.java     # Core implementation (ftCensorVowels)
```

---

## 🚀 Build & Run

From the `base/01/java/` directory:

### 1. Compile
Compile both `Main.java` and the `utils` package into the `out/` directory:
```bash
javac -d out Main.java utils/Mylib.java
```

### 2. Run Tests
Execute `Main` with assertions enabled (`-ea`) and the classpath pointing to `out/` (`-cp out`):
```bash
java -ea -cp out Main
```

### Expected Output
* **OK `[100/100]`:** All `assert` checks pass and the terminal prints:
  ```text
  Ex01: OK [100/100]
  ```
* **KO `[0/100]`:** Throws an `AssertionError` or `NullPointerException` if an edge case fails.

---

## 🧪 Self-Validation Tests (`Main.java`)

```java
import static utils.Mylib.*;

public class Main {
    public static void main(String[] args) {
        assert ftCensorVowels("Vigo").equals("V*g*");
        assert ftCensorVowels("AEIOUaeiou").equals("**********");
        assert ftCensorVowels("42").equals("42");
        assert ftCensorVowels("").equals("");
        assert ftCensorVowels(null).equals("");
        System.out.println("\033[32mEx01: OK [100/100]\033[0m");
    }
}
```

