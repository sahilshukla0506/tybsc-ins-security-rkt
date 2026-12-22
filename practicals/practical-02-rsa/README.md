# Practical 02 — RSA Encryption & Decryption

**Aim:** Implement the RSA algorithm for public-key encryption and decryption, and explore its properties and security considerations.

Original handout (covers Practicals 2–5): [`ins-practical-02-to-05.pdf`](ins-practical-02-to-05.pdf)

## Files Included

| File | Description |
|---|---|
| [`java/RSA.java`](java/RSA.java) | Interactive prime check, key generation `(e, n)` & `(d, n)`, encryption & decryption using `BigInteger.modPow()` |
| [`python/rsa_cipher.py`](python/rsa_cipher.py) | Extended Euclidean `mod_inverse`, random coprime `e`, character-by-character encrypt/decrypt with `p = 61, q = 53` |

## Fixes Applied from Handout
- **Java (`RSA.java`):** Fixed misplaced braces around the `q` prime-validation loop in the original DOCX/PDF, and replaced `Math.pow(data, e) % n` with `BigInteger.modPow()` to avoid floating-point precision overflow.
- **Python (`rsa_cipher.py`):** Replaced `(ord(char) ** key) % n` with `pow(ord(char), key, n)` for fast, exact modular exponentiation.

## How to Run

```bash
# Java (example: p=11, q=13, e=7, data=9)
javac java/RSA.java && java -cp java RSA

# Python
python3 python/rsa_cipher.py
```

> **Security Note:** Textbook RSA without OAEP padding and with small primes is strictly for learning — never use it in production.
