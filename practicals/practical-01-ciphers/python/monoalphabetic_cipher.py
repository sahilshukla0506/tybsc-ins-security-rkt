def generate_cipher_key(shift: int) -> dict:
    alphabet = "abcdefghijklmnopqrstuvwxyz"
    shift %= 26
    shifted_alphabet = alphabet[shift:] + alphabet[:shift]
    return dict(zip(alphabet, shifted_alphabet))


def encrypt(message: str, key: dict) -> str:
    encrypted_message = ""
    for char in message:
        if char.isalpha():
            if char.islower():
                encrypted_message += key[char]
            else:
                encrypted_message += key[char.lower()].upper()
        else:
            encrypted_message += char
    return encrypted_message


def decrypt(ciphertext: str, key: dict) -> str:
    reverse_key = {v: k for k, v in key.items()}
    decrypted_message = ""
    for char in ciphertext:
        if char.isalpha():
            if char.islower():
                decrypted_message += reverse_key[char]
            else:
                decrypted_message += reverse_key[char.lower()].upper()
        else:
            decrypted_message += char
    return decrypted_message


def main() -> None:
    shift = int(input("Enter the shift value for the cipher: "))
    key = generate_cipher_key(shift)
    choice = input("Encrypt or decrypt? (e/d): ").lower()
    if choice == "e":
        plaintext = input("Enter the message to encrypt: ")
        print("Encrypted message:", encrypt(plaintext, key))
    elif choice == "d":
        ciphertext = input("Enter the message to decrypt: ")
        print("Decrypted message:", decrypt(ciphertext, key))
    else:
        print("Invalid choice. Please enter 'e' for encrypt or 'd' for decrypt.")


if __name__ == "__main__":
    main()
