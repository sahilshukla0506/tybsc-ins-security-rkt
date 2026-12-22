# Information & Network Security (T.Y. B.Sc. CS — Sem V, USCSP502)

Course notes, practical journal, extracted **Java** and **Python** implementations, Cisco Packet Tracer **IPsec** configs, question bank, and reference manuals for **Information & Network Security** (`USCSP502`) at **Seva Sadan's R. K. Talreja College of Arts, Science & Commerce** (University of Mumbai).

## Repository Structure

| Path | Description |
|---|---|
| [`index/`](index/) | Official index pages for **2024–25** (`.pdf` + `.xlsx`) and **2023–24** (`.pdf`) |
| [`notes/`](notes/) | Chapter 1 Introduction, Unit 1 & Unit 3 notes (`.docx`), and the 395-page reference textbook PDF |
| [`practicals/`](practicals/) | Complete journal PDF (`INS PRACTICALS(1-9).pdf`), code sheet (`.docx`), and 9 organized practical folders with clean Java/Python source files & READMEs |
| [`study-resources/`](study-resources/) | Important Question Bank (35p), Assignments, Unit Test paper (T.Y. B.Sc. IT Sem V), and 2024 Practical Exam Slips |
| [`references/`](references/) | Additional external reference manuals (Maharashtra College & Ahmedabad Institute of Technology), credited in [`references/README.md`](references/README.md) |

## Practicals Index (2024–25 Syllabus)

| # | Practical | Languages / Tools | Folder |
|---:|---|---|---|
| 1 | Substitution & Transposition Ciphers (Caesar, Monoalphabetic, Polyalphabetic, Vernam, Playfair, Rail Fence, Simple Columnar) | Java, Python | [`practical-01-ciphers/`](practicals/practical-01-ciphers/) |
| 2 | RSA Encryption & Decryption | Java, Python | [`practical-02-rsa/`](practicals/practical-02-rsa/) |
| 3 | Message Authentication Codes & Hashing (MD5, SHA-1, HMAC-SHA256) | Java, Python | [`practical-03-mac-hashing/`](practicals/practical-03-mac-hashing/) |
| 4 | Digital Signatures (DSA + SHA-256) & HMAC-SHA1 | Java, Python | [`practical-04-digital-signatures/`](practicals/practical-04-digital-signatures/) |
| 5 | Diffie-Hellman Key Exchange (UDP Socket + Standalone) | Java, Python | [`practical-05-diffie-hellman/`](practicals/practical-05-diffie-hellman/) |
| 6 | IP Security (IPsec) Site-to-Site VPN Configuration | Cisco Packet Tracer | [`practical-06-ipsec/`](practicals/practical-06-ipsec/) |
| 7 | Web Security with SSL/TLS | Java Sockets | [`practical-07-ssl-tls/`](practicals/practical-07-ssl-tls/) |
| 8 | Malware Analysis & Detection (MalwareBazaar / VirusShare / VirusTotal) | Analysis Guide | [`practical-08-malware-analysis/`](practicals/practical-08-malware-analysis/) |
| 9 | Firewall Configuration & Rule-based Filtering | Windows Defender Firewall | [`practical-09-firewall-filtering/`](practicals/practical-09-firewall-filtering/) |

## Running the Code

- **Java (JDK 8+):**
  ```bash
  javac FileName.java && java FileName
  ```
- **Python (3.8+):**
  ```bash
  python3 script_name.py
  ```
  *(Practical 4's `dsa_signature.py` requires `pip install cryptography`.)*

## Notes on Cleanup & Errata

- **Excluded unrelated / duplicate files:**
  - `gitfile upload (1).pdf` (unrelated GitHub tutorial screenshot PDF)
  - `Assignments of INS.docx` and `QUESTIONS OF INS.docx` (identical `.docx` duplicates of the included `.pdf` files)
- **Syllabus numbering across years:** The **2023–24** index (`index/ins-index-2023-24.pdf`) lists 10 practicals (including *Intrusion Detection System* as #8, shifting *Malware Analysis* to #9 and *Firewall* to #10) and also has a copy-paste header typo reading *"PRINCIPLES OF OPERATING SYSTEMS"*. This repo follows the newer **2024–25** numbering (Practicals 1–9).
- **Code fixes applied:** Original handout typos (missing braces, duplicate substitution letter `'x'` in Monoalphabetic Cipher, missing `InvalidSignature` import in DSA, `Math.pow` precision overflow in RSA) were corrected in the extracted `.java` / `.py` files and documented inside each practical's `README.md`.
- **Security note on Practical 6:** Replace `<PRESHARED_KEY>` in `ipsec-router-configs.txt` with your own lab pre-shared key.
- **Educational disclaimer:** All cryptography, malware-analysis, and firewall material is strictly for **authorized academic learning and isolated lab environments**.
