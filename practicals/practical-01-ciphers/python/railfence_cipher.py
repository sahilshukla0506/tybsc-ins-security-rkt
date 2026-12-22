def rail_fence_encrypt(txt: str) -> str:
    result = ""
    for i in range(len(txt)):
        if i % 2 == 0:
            result += txt[i]
    for i in range(len(txt)):
        if i % 2 != 0:
            result += txt[i]
    return result


def rail_fence_decrypt(ciphertext: str) -> str:
    mid = (len(ciphertext) + 1) // 2
    left = ciphertext[:mid]
    right = ciphertext[mid:]
    result = ""
    for i in range(len(left)):
        result += left[i]
        if i < len(right):
            result += right[i]
    return result


if __name__ == "__main__":
    text = input("Enter the string: ")
    encrypted = rail_fence_encrypt(text)
    print("Encrypted:", encrypted)
    print("Decrypted:", rail_fence_decrypt(encrypted))
