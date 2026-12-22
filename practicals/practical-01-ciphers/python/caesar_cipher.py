def encrypt(text: str, s: int) -> str:
    result = ""
    for char in text:
        if char.isupper():
            result += chr((ord(char) + s - 65) % 26 + 65)
        elif char.islower():
            result += chr((ord(char) + s - 97) % 26 + 97)
        else:
            result += char
    return result


if __name__ == "__main__":
    text = input("Enter the text to encrypt: ")
    s = 3
    print("Text:   " + text)
    print("Shift:  " + str(s))
    cipher = encrypt(text, s)
    print("Cipher: " + cipher)
    print("Plain:  " + encrypt(cipher, -s))
