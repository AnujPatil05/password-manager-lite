# password-manager-lite
A secure command-line password manager using a Doubly Linked List, AES encryption, and clipboard expiry
# ----- Secure CLI Password Manager

A robust, **command-line password manager built in Java** that demonstrates advanced data structures and real-world security practices — far beyond a typical CRUD app.




###  Security
- All credentials are encrypted at rest using **AES-256 (CBC mode)**.
- The encryption key is derived using **PBKDF2 with HMAC-SHA256**

###  Secure Clipboard with Timed Expiry
- Passwords copied to the clipboard **auto-clear after 15 seconds**.
- Demonstrates **system-level interaction** using `java.awt.Toolkit` and **multi-threading** with `java.util.Timer`.

---

##  Core Features

- Add, find, and delete credentials
- Secure password copy to clipboard (auto-expiry in 15 sec)
- Multi-level **Undo** and **Redo** operations
- AES-encrypted file persistence
- Master password to protect the vault

---

##  Tech Stack

- **Java 8+**
- **Java Cryptography Architecture (JCA)**
  - AES-256 Encryption (with CBC & IV)
  - PBKDF2WithHmacSHA256 key derivation
- **Gson** – for JSON serialization before encryption

---
##  For Running :
Compile :
          javac -cp "src;lib/gson-2.10.1.jar" src/com/passwordmanager/Main.java -d bin

Run:
          java -cp "bin;lib/gson-2.10.1.jar" com.passwordmanager.Main

