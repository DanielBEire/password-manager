package com.DanielBEire.passwordmanager;

import com.DanielBEire.passwordmanager.model.PasswordEntry;
import com.DanielBEire.passwordmanager.service.CryptoService;
import com.DanielBEire.passwordmanager.service.StorageService;

import javax.crypto.SecretKey;
import java.io.Console;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App {

    private static final String VAULT_FILE = "vault.dat";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StorageService storage = new StorageService(VAULT_FILE);
        List<PasswordEntry> entries = storage.loadEntries();

        System.out.println("--- Secure Password Manager ---");
        // FIX #1: The scanner is now passed to the method
        String masterPassword = readMasterPassword(scanner);

        if (masterPassword == null || masterPassword.isEmpty()) {
            System.err.println("Master password cannot be empty.");
            return;
        }

        System.out.println("\nWelcome! Vault is ready.");

        while (true) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addPassword(scanner, entries, masterPassword);
                    break;
                case "2":
                    getPassword(scanner, entries, masterPassword);
                    break;
                case "3":
                    listWebsites(entries);
                    break;
                case "4":
                    try {
                        storage.saveEntries(entries);
                        System.out.println("Vault saved. Exiting safely.");
                        scanner.close(); // This closes the one and only scanner
                        return;
                    } catch (IOException e) {
                        System.err.println("FATAL: Could not save vault file! " + e.getMessage());
                        return;
                    }
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void addPassword(Scanner scanner, List<PasswordEntry> entries, String masterPassword) {
        try {
            System.out.print("Enter website: ");
            String website = scanner.nextLine();
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            System.out.print("Enter password to save: ");
            String password = scanner.nextLine();

            byte[] salt = CryptoService.generateSalt();
            byte[] iv = CryptoService.generateIv();
            SecretKey key = CryptoService.getKeyFromPassword(masterPassword, salt);
            String encryptedPassword = CryptoService.encrypt(password, key, iv);

            entries.add(new PasswordEntry(website, username, salt, iv, encryptedPassword.getBytes()));
            System.out.println("✅ Password for " + website + " saved successfully!");

        } catch (Exception e) {
            System.err.println("Error saving password: " + e.getMessage());
        }
    }

    private static void getPassword(Scanner scanner, List<PasswordEntry> entries, String masterPassword) {
        System.out.print("Enter website to retrieve: ");
        String websiteToFind = scanner.nextLine();

        Optional<PasswordEntry> foundEntry = entries.stream()
            .filter(e -> e.getWebsite().equalsIgnoreCase(websiteToFind))
            .findFirst();

        if (foundEntry.isPresent()) {
            try {
                PasswordEntry entry = foundEntry.get();
                SecretKey key = CryptoService.getKeyFromPassword(masterPassword, entry.getSalt());
                String decryptedPassword = CryptoService.decrypt(new String(entry.getEncryptedPassword()), key, entry.getIv());

                System.out.println("\n--- Details for " + entry.getWebsite() + " ---");
                System.out.println("Username: " + entry.getUsername());
                System.out.println("Password: " + decryptedPassword);
                System.out.println("--------------------------");

            } catch (Exception e) {
                System.err.println("Could not decrypt password. Is your master password correct?");
            }
        } else {
            System.out.println("❌ No entry found for '" + websiteToFind + "'.");
        }
    }

    private static void listWebsites(List<PasswordEntry> entries) {
        if (entries.isEmpty()) {
            System.out.println("Your vault is empty.");
            return;
        }
        System.out.println("\n--- Websites in Vault ---");
        entries.forEach(e -> System.out.println("- " + e.getWebsite()));
        System.out.println("-------------------------");
    }

    private static void printMenu() {
        System.out.println("\n[1] Add Password | [2] Get Password | [3] List Websites | [4] Save & Exit");
        System.out.print("Choose an option: ");
    }

    // FIX #2: The method now accepts the scanner as a parameter
    private static String readMasterPassword(Scanner scanner) {
        Console console = System.console();
        if (console == null) {
            System.out.println("Warning: Console not available, password will be visible.");
            System.out.print("Enter your master password: ");
            return scanner.nextLine(); // It reuses the main scanner
        }
        char[] passwordArray = console.readPassword("Enter your master password: ");
        return new String(passwordArray);
    }
}