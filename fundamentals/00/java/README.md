# Ex00: `ft_count_placeholders` — String Traversal and `%` Handling ## 📋 Description & Objective
In this exercise, you implement a basic format string parser (similar to `printf`) aimed at counting how many valid placeholders are present inside a `fmt` string.

### What You Will Learn
* Traversing a string character by character in Java while properly managing indices and avoiding `StringIndexOutOfBoundsException`.
* Handling **edge cases**: `null` strings, the `%%` escape sequence, and a trailing standalone `%`.
* Organizing code into packages/classes and separating logic from validation tests (`assert`).
* Compiling and running Java programs from the terminal using output directories and classpaths.

---

## 🛠️ Specifications & Constraints
* **File to submit:** `Ex00.java`
* **Method signature:**
  ```java
  public static int ftCountPlaceholders(String fmt)
  ```
* **Allowed functions:**
  * `String.length()`
  * `String.charAt()`

### Rules
1. Count how many valid placeholders exist in the string `fmt`.
2. A placeholder is valid when `'%'` is followed by **any character except another `'%'`** (`"%%"` represents a literal `%` and does not consume arguments).
3. If `'%'` is the last character of the string (e.g., `"hello %"`) or if `fmt == null`, return `-1`.

---

## 🚀 Build & Test

### 1. Build (Compilation)
Compile the source file and output the generated `.class` files into the `out/` directory:
```bash
javac -d out Main.java
```
*(If using separate files with a package, e.g., `Main.java` and `utils/Mylib.java`, compile with: `javac -d out Main.java utils/Mylib.java`)*

### 2. Test & Execution
Run the program with assertions enabled to validate all test cases:
```bash
java -ea -cp out Main 
```

### 🔍 Flag Explanations
* **`-d out`** (*directory*): instructs the `javac` compiler to place compiled `.class` files inside the `out` folder (creating it automatically if it does not exist) instead of mixing them with `.java` source files.
* **`-ea`** (*enable assertions*): enables `assert` checks in the JVM. **Without this flag, Java completely ignores all `assert` statements** and will not report failed tests.
* **`-cp out`** (*classpath*): tells the JVM where to look for compiled `.class` files to execute, pointing to the `out` directory.

---

## 🧪 Self-Validation Test (`main`)
```java
public static void main(String[] args) {
    assert ftCountPlaceholders("Ciao %s!") == 1;
    assert ftCountPlaceholders("Nome: %s, Eta: %d, Hex: %x") == 3;
    assert ftCountPlaceholders("Sconto 50%% su %s") == 1;
    assert ftCountPlaceholders("Nessun segnaposto") == 0;
    assert ftCountPlaceholders("Errore finale %") == -1;
    assert ftCountPlaceholders(null) == -1;
    System.out.println("\033[32mEx00: OK [100/100]\033[0m");
}
```
 
