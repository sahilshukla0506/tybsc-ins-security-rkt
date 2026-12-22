# Practical 09 — Firewall Configuration & Rule-based Filtering

**Aim:** Configure and test firewall rules to control network traffic, filter packets based on specified criteria, and protect network resources from unauthorized access.

> **Numbering Note:** Listed as **Practical 9** in the **2024–25** syllabus (`INS PRACTICALS(1-9).pdf`), **Practical 8** in `ins-practical-09-firewall.pdf`, and **Practical 10** in the **2023–24** document (stored inside [`../practical-08-malware-analysis/ins-practical-09-10-malware-firewall.docx`](../practical-08-malware-analysis/ins-practical-09-10-malware-firewall.docx)).

Original document: [`ins-practical-09-firewall.pdf`](ins-practical-09-firewall.pdf)

## Common Ports Reference

| Port | Protocol | Service |
|---:|---|---|
| `20` / `21` | TCP | FTP (data / control) |
| `22` | TCP | SSH |
| `25` | TCP | SMTP |
| `53` | UDP | DNS |
| `80` | TCP | HTTP |
| `110` | TCP | POP3 |
| `443` | TCP | HTTPS (SSL/TLS) |

## Three Rule-based Filtering Tasks (Windows Defender Firewall)

Open **Windows Defender Firewall → Advanced settings** and create matching **Inbound** and **Outbound** rules:

1. **Block HTTP & HTTPS by Port:** `New Rule → Port → TCP → Specific ports: 80, 443 → Block the connection`.
2. **Block an Application (e.g., Chrome / VMware):** `New Rule → Custom (or Program) → Select executable path → Block the connection`.
3. **Block a Website by IP Address:**
   - Look up IPv4 addresses: `nslookup geeksforgeeks.org`
   - `New Rule → Custom → Scope → Remote IP addresses → These IP addresses → Add → Block the connection`.

> **Lab Cleanup:** Remember to **disable or delete** the test blocking rules once verified so normal web access is restored!
