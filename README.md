# 🧵 Run Length Encoding Utility

A lightweight Java implementation of Run Length Encoding (RLE) — a simple form of lossless data compression that replaces sequences of repeated characters with a single character and count.

This utility provides encoding functionality, along with unit tests to ensure correctness and robustness.

---

## 📦 Features

- Encode strings using Run Length Encoding
- Handles edge cases like empty input, single characters, and non-alphabetic symbols
- Stateless and thread-safe
- Fully tested with JUnit

---

## 🛠️ Usage

### Encoding

```java
String encoded = RunLengthEncoding.encode("aaabbc");
System.out.println(encoded); // Output: a3b2c1