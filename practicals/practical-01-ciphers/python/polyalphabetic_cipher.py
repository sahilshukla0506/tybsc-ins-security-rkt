def generate_key(string: str, key: str) -> str:
    key_list = list(key)
    if len(string) == len(key_list):
        return "".join(key_list)
    for i in range(len(string) - len(key_list)):
        key_list.append(key_list[i % len(key_list)])
    return "".join(key_list)


def cipher_text(string: str, key: str) -> str:
    result = []
    for i in range(len(string)):
        x = (ord(string[i]) + ord(key[i])) % 26
        x += ord("A")
        result.append(chr(x))
    return "".join(result)


def original_text(ciphertext: str, key: str) -> str:
    result = []
    for i in range(len(ciphertext)):
        x = (ord(ciphertext[i]) - ord(key[i]) + 26) % 26
        x += ord("A")
        result.append(chr(x))
    return "".join(result)


if __name__ == "__main__":
    string = input("Enter the string to encrypt (A-Z only): ").upper()
    keyword = input("Enter the keyword (A-Z only): ").upper()
    key = generate_key(string, keyword)
    encrypted = cipher_text(string, key)
    print("Ciphertext:    ", encrypted)
    print("Decrypted text:", original_text(encrypted, key))
