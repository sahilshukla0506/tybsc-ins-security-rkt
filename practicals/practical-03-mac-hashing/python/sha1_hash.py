import hashlib


def calculate_sha1(message: str) -> str:
    sha1_object = hashlib.sha1()
    sha1_object.update(message.encode("utf-8"))
    return sha1_object.hexdigest()


if __name__ == "__main__":
    message = "This is a message"
    print(f"SHA-1 Hash: {calculate_sha1(message)}")
