# Practical 06 — IP Security (IPsec) Configuration

**Aim:** Configure a Site-to-Site IPsec VPN tunnel on Cisco routers in **Cisco Packet Tracer** to provide confidential, authenticated communication between two private LANs.

Original files:
- [`ins-practical-06.pdf`](ins-practical-06.pdf)
- [`ins-practical-06-ipsec-config.docx`](ins-practical-06-ipsec-config.docx)
- [`ipsec-router-configs.txt`](ipsec-router-configs.txt) *(cleaned CLI commands)*

## Network Topology

```mermaid
flowchart LR
    PC0["PC0\n192.168.1.2/24\nGW 192.168.1.1"] --- SW0["Switch0\n2960-24TT"] --- R1["R1 (1941)\ng0/1: 192.168.1.1\ng0/0: 20.0.0.1/8"]
    R1 ===|"IPsec VPN Tunnel\n(ESP AES-256 + SHA-HMAC)"| R0["R0 (1941 - ISP)\ng0/1: 20.0.0.2/8\ng0/0: 30.0.0.2/8"]
    R0 === R2["R2 (1941)\ng0/0: 30.0.0.1/8\ng0/1: 192.168.2.1"]
    R2 --- SW1["Switch1\n2960-24TT"] --- PC1["PC1\n192.168.2.2/24\nGW 192.168.2.1"]
```

## IP Addressing Table

| Device | Interface | IP Address | Subnet Mask | Default Gateway |
|---|---|---|---|---|
| PC0 | FastEthernet0 | `192.168.1.2` | `255.255.255.0` | `192.168.1.1` |
| PC1 | FastEthernet0 | `192.168.2.2` | `255.255.255.0` | `192.168.2.1` |
| R0 (1941) | `g0/0` / `g0/1` | `30.0.0.2` / `20.0.0.2` | `255.0.0.0` | — |
| R1 (1941) | `g0/0` / `g0/1` | `20.0.0.1` / `192.168.1.1` | `255.0.0.0` / `255.255.255.0` | — |
| R2 (1941) | `g0/0` / `g0/1` | `30.0.0.1` / `192.168.2.1` | `255.0.0.0` / `255.255.255.0` | — |

## Key Steps Summary

1. Assign IPs and default routes (`ip route 0.0.0.0 0.0.0.0 ...`) on `R1` and `R2`.
2. Enable the `securityk9` license package on `R1` and `R2`, save config, and `reload`.
3. Define matching interesting-traffic **ACL 100**, **ISAKMP policy 10** (`aes 256`, `pre-share`, DH `group 5`), pre-shared key, and **IPsec transform-set** (`esp-aes 256 esp-sha-hmac`).
4. Create `crypto map IPSEC-MAP 10 ipsec-isakmp` and apply it to `interface g0/0` on both routers.
5. Verify by pinging `192.168.2.2` from `PC0` (and inspecting `show crypto isakmp sa` / `show crypto ipsec sa`).

> **Note:** Replace `<PRESHARED_KEY>` in [`ipsec-router-configs.txt`](ipsec-router-configs.txt) with your lab key before pasting. The first ping typically times out while IKE/IPsec Security Associations negotiate.
