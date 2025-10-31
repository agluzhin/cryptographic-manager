package org.example.core;

import org.example.core.encryptors.TextEncryptor;
import org.example.core.decryptors.TextDecryptor;
import org.example.core.constants.CryptographicConstants;

public class CryptographicManager {
    protected TextEncryptor te;
    protected TextDecryptor td;

    public CryptographicManager() {
        te = new TextEncryptor();
        td = new TextDecryptor();
        setupSchemas();
    }

    private void setupSchemas() {
        StringBuilder schemasData = new StringBuilder();

        schemasData.append(CryptographicConstants.ENGLISH_LETTERS_LOWER);
        schemasData.append(CryptographicConstants.ENGLISH_LETTERS_UPPER);
        schemasData.append(CryptographicConstants.RUSSIAN_LETTERS_LOWER);
        schemasData.append(CryptographicConstants.RUSSIAN_LETTERS_UPPER);
        schemasData.append(CryptographicConstants.DIGITS);
        schemasData.append(CryptographicConstants.SYMBOLS);

        for (int i = 0; i < schemasData.length(); i++) {
            char currentItem = schemasData.charAt(i);
            te.encryptSchema.put(currentItem, (int) currentItem);
            td.decryptSchema.put((int) currentItem, currentItem);
        }
    }

    public String getEncrypt(String textToEncrypt) {
        return te.encrypt(textToEncrypt, te.encryptSchema);
    }

    public String getDecrypt(String textToDecrypt) {
        return td.decrypt(textToDecrypt, td.decryptSchema);
    }
}
