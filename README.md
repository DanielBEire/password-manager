Secure Command-Line Password Manager
A simple yet secure command-line password manager built with Java. This application allows you to store and retrieve website credentials, which are encrypted using a single master password. The entire vault is stored locally in an encrypted file, vault.dat.

Features
Add Credentials: Save website names, usernames, and passwords.

Retrieve Credentials: Decrypt and view saved passwords for a specific website.

List All Entries: View a list of all websites stored in your vault.

Secure Local Storage: All entries are saved to an encrypted local file (vault.dat).

Security Features
This password manager was built with security as a top priority. Instead of using simple encryption, it employs a robust, multi-layered approach to protect your data.

Master Password: Your entire vault is protected by a single master password that you create.

PBKDF2 Key Derivation: The master password is never used directly for encryption. Instead, it's run through the PBKDF2WithHmacSHA256 algorithm. This is a key-stretching function that makes brute-force attacks significantly more difficult and time-consuming.

Unique Salt for Each Entry: Each password entry is hashed with a unique, randomly generated 16-byte salt. This ensures that even if two identical passwords are stored, their encrypted versions will be completely different, protecting against rainbow table attacks.

AES-256 Encryption: The actual password data is encrypted using AES-256, the industry standard for symmetric encryption, in CBC mode with PKCS5 padding.

Unique Initialization Vector (IV): Each encryption operation uses a unique, randomly generated 16-byte IV to ensure that identical passwords encrypt to different ciphertexts, adding another layer of security.

Technologies Used
Java: Core programming language.

Java Cryptography Architecture (JCA): Used for all encryption and hashing operations (AES, PBKDF2).

Apache Maven: Used for project management and building the application.

Prerequisites
To build and run this project, you will need:

Java Development Kit (JDK) 11 or higher.

Apache Maven.

How to Run
Clone the repository:

git clone [https://github.com/DanielBEire/password-manager.git](https://github.com/DanielBEire/password-manager.git)
cd password-manager

Compile and run the application using the Maven Wrapper:

On Windows (PowerShell):

.\mvnw.cmd compile exec:java

On Mac/Linux:

./mvnw compile exec:java

The application will start in your terminal. The first time you run it, it will create an encrypted vault.dat file in the project directory.

How to Use
Once the application is running, you will be prompted to enter your master password. After that, you can use the following commands:

1 - Add Password: Prompts for a website, username, and the password you want to save.

2 - Get Password: Prompts for a website name and displays the stored username and password.

3 - List Websites: Shows all the websites you have saved in the vault.

4 - Save & Exit: Saves any new entries to the vault.dat file and safely exits the application.

Project Structure
The project follows a standard Maven directory layout to separate concerns.
