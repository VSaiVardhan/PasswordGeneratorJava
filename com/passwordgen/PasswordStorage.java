package com.passwordgen;

import java.io.File;
import java.io.FileWriter;
import javax.crypto.SecretKey;

public class PasswordStorage {

    public static void saveEncrypted(String password, SecretKey key) throws Exception {

        new File("passwords").mkdirs(); // auto-create

        String encrypted = EncryptionUtil.encrypt(password, key);

        try (FileWriter fw = new FileWriter("passwords/encrypted_passwords.txt", true)) {
            fw.write(encrypted + "\n");
        }
    }
}