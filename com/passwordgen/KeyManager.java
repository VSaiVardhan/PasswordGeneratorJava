package com.passwordgen;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Base64;
import javax.crypto.SecretKey;

public class KeyManager {

    private static final String KEY_FILE = "passwords/secret.key";

    public static SecretKey loadOrGenerateKey() throws Exception {
        File folder = new File("passwords");
        folder.mkdirs(); // auto-create folder

        File keyFile = new File(KEY_FILE);

        if (keyFile.exists()) {
            byte[] encoded = java.nio.file.Files.readAllBytes(keyFile.toPath());
            return new javax.crypto.spec.SecretKeySpec(Base64.getDecoder().decode(encoded), "AES");
        }

        SecretKey key = EncryptionUtil.generateKey();
        saveKey(key);
        return key;
    }

    private static void saveKey(SecretKey key) throws Exception {
        FileOutputStream fos = new FileOutputStream(KEY_FILE);
        fos.write(Base64.getEncoder().encode(key.getEncoded()));
        fos.close();
    }
}