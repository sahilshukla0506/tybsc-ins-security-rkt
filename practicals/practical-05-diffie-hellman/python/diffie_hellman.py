if __name__ == "__main__":
    p = 23  # Prime modulus
    g = 9   # Primitive root / generator

    print(f"Public prime P: {p}")
    print(f"Public base  G: {g}")

    a = 4  # Alice's private key
    print(f"Secret number for Alice: {a}")
    x = pow(g, a, p)

    b = 6  # Bob's private key
    print(f"Secret number for Bob:   {b}")
    y = pow(g, b, p)

    ka = pow(y, a, p)
    kb = pow(x, b, p)

    print(f"Shared secret key for Alice: {ka}")
    print(f"Shared secret key for Bob:   {kb}")
