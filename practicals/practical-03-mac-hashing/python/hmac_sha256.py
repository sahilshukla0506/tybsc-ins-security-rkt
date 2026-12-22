import hashlib
import hmac


def generate_hmac(key: str, message: str) -> str:
    hmac_object = hmac.new(key.encode("utf-8"), message.encode("utf-8"), hashlib.sha256)
    return hmac_object.hexdigest()


if __name__ == "__main__":
    key = "secret_key"
    message = "This is a message"
    print(f"HMAC-SHA256: {generate_hmac(key, message)}")
