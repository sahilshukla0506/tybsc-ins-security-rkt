# Practical 01 — Substitution & Transposition Ciphers

**Aim:** Design and implement algorithms to encrypt and decrypt messages using classical substitution and transposition techniques.

Original handout: [`ins-practical-01.pdf`](ins-practical-01.pdf)

## Files Included

### Java (`java/`)
| File | Type | Notes |
|---|---|---|
| [`CaesarCipher.java`](java/CaesarCipher.java) | Substitution | Fixed shift `+3` / `-3` over ASCII codes |
| [`MonoAlphabetic.java`](java/MonoAlphabetic.java) | Substitution | Fixed 26-letter permutation *(corrected duplicate `'x'` mapping in original handout: `'s' -> 'u'`)* |
| [`Polyalphabetic.java`](java/Polyalphabetic.java) | Substitution | Vigenere 26×26 tableau (lowercase input) |
| [`Vernam.java`](java/Vernam.java) | Substitution | Bitwise XOR one-time pad demo (`HELLO` ^ `XYZHG`) |
| [`PlayFair.java`](java/PlayFair.java) | Substitution | 5×5 key matrix (`i`/`j` merged), interactive Encrypt/Decrypt menu |
| [`RailFence.java`](java/RailFence.java) | Transposition | 2-rail encryption & decryption *(missing closing brace fixed)* |
| [`SimpleColumnar.java`](java/SimpleColumnar.java) | Transposition | Numeric column key (e.g. `3142`), row-write / column-read |

### Python (`python/`)
| File | Type | Notes |
|---|---|---|
| [`caesar_cipher.py`](python/caesar_cipher.py) | Substitution | Modulo-26 wrap preserving case & non-letters |
| [`monoalphabetic_cipher.py`](python/monoalphabetic_cipher.py) | Substitution | Shift-based dict lookup *(restored displaced line from PDF)* |
| [`polyalphabetic_cipher.py`](python/polyalphabetic_cipher.py) | Substitution | Uppercase A–Z Vigenere encrypt & decrypt |
| [`railfence_cipher.py`](python/railfence_cipher.py) | Transposition | 2-rail encrypt & decrypt |

## How to Run

```bash
# Java
javac java/CaesarCipher.java && java -cp java CaesarCipher

# Python
python3 python/caesar_cipher.py
```
