import random


def gcd(a: int, b: int) -> int:
    while b != 0:
        a, b = b, a % b
    return a


def mod_inverse(a: int, m: int) -> int:
    m0, x0, x1 = m, 0, 1
    if m == 1:
        return 0
    while a > 1:
        q = a // m
        m, a = a % m, m
        x0, x1 = x1 - q * x0, x0
    if x1 < 0:
        x1 += m0
    return x1


def generate_keypair(p: int, q: int):
    n = p * q
    phi = (p - 1) * (q - 1)
    e = random.randrange(2, phi)
    while gcd(e, phi) != 1:
        e = random.randrange(2, phi)
    d = mod_inverse(e, phi)
    return (e, n), (d, n)


def encrypt(pk, plaintext: str):
    key, n = pk
    return [pow(ord(char), key, n) for char in plaintext]


def decrypt(pk, ciphertext):
    key, n = pk
    return "".join(chr(pow(char, key, n)) for char in ciphertext)


if __name__ == "__main__":
    p, q = 61, 53
    public, private = generate_keypair(p, q)
    print("Public key: ", public)
    print("Private key:", private)

    message = "Hello"
    encrypted_msg = encrypt(public, message)
    print("Encrypted message:", encrypted_msg)
    decrypted_msg = decrypt(private, encrypted_msg)
    print("Decrypted message:", decrypted_msg)
