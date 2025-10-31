package org.example.core.encryptors;

import java.util.HashMap;
import org.example.interfaces.Encryptor;

public class TextEncryptor implements Encryptor {
    public HashMap<Character, Integer> encryptSchema;

    public TextEncryptor() {
        encryptSchema = new HashMap<Character, Integer>();
    }

    @Override
    public String encrypt(String phraseToEncrypt, HashMap<Character, Integer> encryptSchema) {
        try {
            if (phraseToEncrypt == null || phraseToEncrypt.trim().isEmpty()) {
                throw new IllegalArgumentException("текст не может быть полностью пустым");
            }

            StringBuilder result = new StringBuilder();
            for (int i = 0; i < phraseToEncrypt.length(); i++) {
                char currentItem = phraseToEncrypt.charAt(i);
                Integer currentItemValue = encryptSchema.get(currentItem);
                if (currentItemValue != null) {
                    result.append(currentItemValue);
                    result.append("-");
                } else {
                    throw new IllegalArgumentException("текст не может содержать неподдерживаемые символы");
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
}
