# Secure Password Strength Checker

Computer Security (CE354) course project at the German Jordanian University (2025).
A Java desktop application that checks how strong a password is in real time,
explains why it is weak and shows how to make it stronger.

## Features
- Checks the password against 5 rules while the user types:
  at least 8 characters, uppercase letters, lowercase letters, digits and special characters
- Strength bar and label: Weak (red), Moderate (orange) or Strong (green)
- Suggestions that list exactly which rules are still missing
- Password confirmation field that checks whether both passwords match
- SHA-256 hash of the password, shown once both passwords match
- Show / Hide button to reveal the password

## Security Principles Used
- **Confidentiality:** the password is hashed with SHA-256 and hidden while typing
- **Authentication:** the confirmation field makes sure the user enters the same password twice
- **User awareness:** the user learns why a password is weak instead of only being told that it is

## How to Run
You need the Java JDK installed.
```
javac SecurePasswordChecker.java
java SecurePasswordChecker
```

## Tech Stack
Java, Swing, Java Security API (MessageDigest, SHA-256), Regular Expressions

## Team
Majd Ammari, Zaid Jaber, Mahmoud Al-Khatib
