# Practical 07 — Web Security with SSL/TLS

**Aim:** Configure and implement secure web communication using SSL/TLS protocols, including certificate management and secure session establishment.

Original document: [`practical-07-ssl-tls.docx`](practical-07-ssl-tls.docx)

## SSL/TLS Handshake Overview

```mermaid
sequenceDiagram
    participant C as Client (Browser)
    participant S as Server (Port 443)
    C->>S: ClientHello (HTTPS request, supported ciphers)
    S->>C: ServerHello + X.509 Certificate + Public Key
    Note over C: Verifies certificate chain with trusted CA
    C->>S: Encrypted pre-master / session key
    Note over S: Decrypts with private key
    C<<->>S: Encrypted application data (symmetric session key)
```

## Files Included

| File | Description |
|---|---|
| [`java/ServerSide.java`](java/ServerSide.java) | Java socket server listening on `localhost:5000` (package `com.company`) |
| [`java/ClientSide.java`](java/ClientSide.java) | Java socket client connecting to `localhost:5000` (type `BYE` to exit) |

## How to Run

```bash
mkdir -p out
javac -d out java/ServerSide.java java/ClientSide.java

# Terminal 1 (Server)
java -cp out com.company.ServerSide

# Terminal 2 (Client)
java -cp out com.company.ClientSide
```

> **Important Technical Note:** Although this practical is titled **Web Security with SSL/TLS**, the college handout's Java code uses plain, **unencrypted** `java.net.Socket` / `java.net.ServerSocket` on port `5000`.  
> To add real TLS encryption in Java:
> 1. Generate a self-signed keystore: `keytool -genkeypair -alias server -keyalg RSA -keysize 2048 -keystore server.jks -validity 365`
> 2. Replace `ServerSocket` / `Socket` with `SSLServerSocketFactory` / `SSLSocketFactory`.
> 3. Pass `-Djavax.net.ssl.keyStore=server.jks` (server) and `-Djavax.net.ssl.trustStore=server.jks` (client) when running.
