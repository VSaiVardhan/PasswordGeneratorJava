package com.passwordgen;

import java.util.Scanner;
import javax.crypto.SecretKey;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        SecretKey key = KeyManager.loadOrGenerateKey();

        System.out.println("=== Password Generator ===");
        System.out.println();

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        System.out.print("Include Uppercase (Y/N): ");
        boolean upper = sc.next().equalsIgnoreCase("Y");

        System.out.print("Include Lowercase (Y/N): ");
        boolean lower = sc.next().equalsIgnoreCase("Y");

        System.out.print("Include Digits (Y/N): ");
        boolean digits = sc.next().equalsIgnoreCase("Y");

        System.out.print("Include Symbols (Y/N): ");
        boolean symbols = sc.next().equalsIgnoreCase("Y");

        if (!upper && !lower && !digits && !symbols) {
            System.out.println("Error: You must select at least one character set!");
            return;
        }

        // Generate password
        String password = PasswordGenerator.generate(length, upper, lower, digits, symbols);

        System.out.println("\nGenerated Password: " + password);

        // Strength meter
        String strength = PasswordGenerator.getStrength(length, upper, lower, digits, symbols);
        System.out.println("Password Strength: " + strength);

        // Save option
        System.out.print("\nSave encrypted password? (Y/N): ");
        if (sc.next().equalsIgnoreCase("Y")) {
            PasswordStorage.saveEncrypted(password, key);
            System.out.println("Saved to passwords/encrypted_passwords.txt");
        }

        System.out.println("Done!");
    }
}