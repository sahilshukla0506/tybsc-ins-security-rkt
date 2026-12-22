# Practical 03 — Message Authentication Codes (MACs) & Hashing

**Aim:** Implement algorithms to generate and verify message authentication codes (MACs) and cryptographic message digests for ensuring data integrity and authenticity.

## Files Included

| File | Algorithm | Notes |
|---|---|---|
| [`java/MD5.java`](java/MD5.java) | MD5 | Uses `java.security.MessageDigest` *(fixed misplaced brace + zero-padding to 32 hex chars)* |
| [`python/md5_hash.py`](python/md5_hash.py) | MD5 | Uses `hashlib.md5()` |
| [`python/sha1_hash.py`](python/sha1_hash.py) | SHA-1 | Uses `hashlib.sha1()` |
| [`python/hmac_sha256.py`](python/hmac_sha256.py) | HMAC-SHA256 | Keyed MAC using `hmac.new(..., hashlib.sha256)` |

## How to Run

```bash
javac java/MD5.java && java -cp java MD5

python3 python/md5_hash.py
python3 python/sha1_hash.py
python3 python/hmac_sha256.py
```

> **Security Note:** Both **MD5** and **SHA-1** are cryptographically broken against collision attacks. Use **SHA-256 / SHA-3** and **HMAC-SHA256** (or higher) for real applications.
