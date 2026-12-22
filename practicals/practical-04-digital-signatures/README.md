# Practical 04 — Digital Signatures & HMAC-SHA1

**Aim:** Implement digital signature algorithms (DSA / RSA-based signatures) and HMAC-SHA1 to verify the integrity and authenticity of signed messages.

## Files Included

| File | Algorithm | Notes |
|---|---|---|
| [`java/HMAC.java`](java/HMAC.java) | HMAC-SHA1 | Java `javax.crypto.Mac` (`HmacSHA1`) with `SecretKeySpec` |
| [`python/dsa_signature.py`](python/dsa_signature.py) | DSA + SHA-256 | Uses `cryptography` library *(added missing `from cryptography.exceptions import InvalidSignature` import)* |

## How to Run

```bash
# Java
javac java/HMAC.java && java -cp java HMAC

# Python
pip install cryptography
python3 python/dsa_signature.py
```

> **Security Note:** Prefer **Ed25519**, **ECDSA (P-256/P-384)**, or **RSA-PSS (≥2048-bit)** with **SHA-256+** for modern production systems; 1024-bit DSA and SHA-1 are legacy algorithms studied here for syllabus purposes.
