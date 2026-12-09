# Ex00: `ft_count_placeholders` (Python) — String Traversal & `%` Handling

## 🎯 Purpose & Goal

### Purpose
Implement a low-level format string parser (inspired by C's `printf`) in Python **from scratch**, without relying on built-in shortcuts like `.count()`, regex (`re`), `.format()`, or `f-strings`.

### Goal (What You Learn)
* **Manual String Traversal:** Iterate through strings index by index (`fmt[i]`) while safely managing boundaries to prevent `IndexError`.
* **Edge-Case Handling:** Properly handle `None` inputs (`is None`), escaped literal percentages (`%%`), and trailing standalone `%` characters.
* **Type Safety in Python:** Write clean, self-documented code using modern Python **Type Hints** (`str | None`, `-> int`, `bool`).
* **Modular Architecture:** Organize reusable helper functions inside a dedicated package (`utils/`) with private-by-convention helpers (`_check`).
* **Automated Testing:** Validate behavior using Python's built-in `assert` statements.

---

## 🛠️ Specifications & Constraints

* **Main / Entry file:** `main.py`
* **Library module:** `utils/lib.py`
* **Function Signature:**
  ```python
  def ft_count_placeholders(fmt: str | None) -> int:
  ```
* **Allowed Built-ins & Constructs:** `len()`, string indexing `fmt[i]`, `while` / `for` loops, basic conditionals (`if` / `elif` / `else`).

### Rules
1. Count how many valid placeholders exist inside `fmt`.
2. A placeholder is valid when `'%'` is followed by **any character except another `'%'`** (`"%%"` represents a literal `%` and does not consume arguments).
3. If `'%'` is the last character of the string (e.g., `"hello %"`) or if `fmt is None`, return `-1`.

---

## 📂 Project Structure

```text
python/
├── main.py          # Entry point with assert self-validation tests
└── utils/
    └── lib.py       # Core implementation (ft_count_placeholders & _check)
```

---

## 🚀 How to Run & Test

Unlike compiled languages such as C or Java, **Python does not require a manual build step** — the interpreter compiles to bytecode on the fly and executes directly.

From the `python/` directory, run:

```bash
python3 main.py
```

### Expected Output
* **OK `[100/100]`:** All `assert` checks pass and the terminal prints:
  ```text
  Ex00: OK [100/100]
  ```
* **KO `[0/100]`:** Raises an `AssertionError`, `IndexError`, or `TypeError` indicating which test case failed.

*(Note: In Python, `assert` statements are **enabled by default**. Passing the `-O` flag like `python3 -O main.py` disables them).*

---

## 🧪 Self-Validation Tests (`main.py`)

```python
from utils.lib import *

if __name__ == "__main__":
    assert ft_count_placeholders("Ciao %s!") == 1
    assert ft_count_placeholders("Nome: %s, Eta: %d, Hex: %x") == 3
    assert ft_count_placeholders("Sconto 50%% su %s") == 1
    assert ft_count_placeholders("Nessun segnaposto") == 0
    assert ft_count_placeholders("Errore finale %") == -1
    assert ft_count_placeholders(None) == -1
    print("\033[32mEx00: OK [100/100]\033[0m")
```
