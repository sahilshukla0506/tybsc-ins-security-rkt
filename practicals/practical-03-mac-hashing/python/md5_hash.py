import hashlib


def generate_md5(message: str) -> str:
    md5_object = hashlib.md5()
    md5_object.update(message.encode("utf-8"))
    return md5_object.hexdigest()


if __name__ == "__main__":
    message = "This is TYCS...!"
    print(f"MD5 Hash: {generate_md5(message)}")
