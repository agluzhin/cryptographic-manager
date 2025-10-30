package org.example.core;

import org.example.interfaces.Encryptor;
import org.example.core.constants.EncryptorConstants;

import java.util.HashMap;

public class TextEncryptor implements Encryptor {
    private final HashMap<Character, Integer> encryptSchema;
    private final HashMap<Integer, Character> decryptSchema;

    public TextEncryptor() {
        this.encryptSchema = new HashMap<Character, Integer>();
        this.decryptSchema = new HashMap<Integer, Character>();
    }

    private void setupSchemas() {
        StringBuilder schemasData = new StringBuilder();

        schemasData.append(EncryptorConstants.ENGLISH_LETTERS_LOWER);
        schemasData.append(EncryptorConstants.ENGLISH_LETTERS_UPPER);
        schemasData.append(EncryptorConstants.RUSSIAN_LETTERS_LOWER);
        schemasData.append(EncryptorConstants.RUSSIAN_LETTERS_UPPER);
        schemasData.append(EncryptorConstants.DIGITS);
        schemasData.append(EncryptorConstants.SYMBOLS);

        for (int i = 0; i < schemasData.length(); i++) {
            char currentItem = schemasData.charAt(i);
            this.encryptSchema.put(currentItem, (int) currentItem);
            this.decryptSchema.put((int) currentItem, currentItem);
        }
    }

    @Override
    public String encrypt(String phraseToEncrypt) {
        try {
            if (phraseToEncrypt == null || phraseToEncrypt.trim().isEmpty()) {
                throw new IllegalArgumentException("послание не может быть полностью пустым.");
            }

            StringBuilder result = new StringBuilder();
            for (int i = 0; i < phraseToEncrypt.length(); i++) {
                char currentItem = phraseToEncrypt.charAt(i);
                Integer currentItemValue = this.encryptSchema.get(currentItem);
                if (currentItemValue != null) {
                    result.append(currentItemValue);
                    result.append("-");
                } else {
                    throw new IllegalArgumentException("послание не может содержать неподдерживаемые символы.");
                }
            }

            if (result.length() > 1) {
                result.deleteCharAt(result.lastIndexOf("-"));
            }

            return result.toString();
        } catch (IllegalArgumentException ex) {
            System.out.printf("\nОшибка: %s.", ex.getMessage());
            return "empty :(";
        }
    }

    @Override
    public String decrypt(String phraseToDecrypt) {
        StringBuilder result = new StringBuilder();
        try {
            if (phraseToDecrypt == null || phraseToDecrypt.trim().isEmpty()) {
                throw new IllegalArgumentException("послание не может быть полностью пустым.");
            }

            String[] phraseItems = phraseToDecrypt.split("-");

            if (!phraseToDecrypt.matches("^[0-9\\-]+$") || phraseItems.length == 0) {
                throw new IllegalArgumentException("неверный формат шифрования послания.");
            }

            for (String item : phraseItems) {
                Character currentItemValue = this.decryptSchema.get(Integer.parseInt(item));
                if (currentItemValue != null) {
                    result.append(currentItemValue);
                } else {
                    throw new IllegalArgumentException("послание не может содержать неподдерживаемые символы.");
                }
            }

            return result.toString();
        } catch (IllegalArgumentException ex) {
            System.out.printf("\nОшибка: %s.", ex.getMessage());
            return "empty :(";
        }
    }
}
