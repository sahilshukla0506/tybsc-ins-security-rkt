# Practical 05 — Diffie-Hellman Key Exchange

**Aim:** Implement the Diffie-Hellman Key Exchange algorithm to securely establish a shared secret key between two entities (Alice and Bob) over an insecure channel.

```mermaid
sequenceDiagram
    participant Alice as Alice (secret a)
    participant Bob as Bob (secret b)
    Note over Alice,Bob: Public parameters: prime p, generator g
    Alice->>Bob: Sends R1 = g^a mod p
    Bob->>Alice: Sends R2 = g^b mod p
    Note over Alice: Computes K1 = R2^a mod p
    Note over Bob: Computes K2 = R1^b mod p
    Note over Alice,Bob: K1 == K2 (shared secret)
```

## Files Included

| File | Description |
|---|---|
| [`java/DHSend.java`](java/DHSend.java) | Alice — UDP client sending `R1` to port `9999` and receiving `R2` |
| [`java/DHRcv.java`](java/DHRcv.java) | Bob — UDP server listening on port `9999`, receiving `R1`, replying with `R2` |
| [`python/diffie_hellman.py`](python/diffie_hellman.py) | Standalone demo (`p = 23, g = 9, a = 4, b = 6`) → shared key `9` |

## How to Run

### Java (run in two terminals — start Bob first!)
```bash
javac java/DHRcv.java java/DHSend.java

# Terminal 1 (Bob)
java -cp java DHRcv

# Terminal 2 (Alice)
java -cp java DHSend
```
Enter matching values of `p` and `g` (e.g., `p = 23, g = 9`) and private secrets `x` (Alice, e.g., `4`) and `y` (Bob, e.g., `6`).

### Python
```bash
python3 python/diffie_hellman.py
```

> **Note:** Unauthenticated Diffie-Hellman is vulnerable to **Man-in-the-Middle (MitM)** attacks. Production protocols (TLS, IPsec, SSH) authenticate key exchange using certificates or signatures.
