package org.example.core.decryptors;

import org.example.interfaces.Decryptor;

import java.util.HashMap;

public class TextDecryptor implements Decryptor {
    public HashMap<Integer, Character> decryptSchema;

    public TextDecryptor() {
        decryptSchema = new HashMap<Integer, Character>();
    }

    @Override
    public String decrypt(String phraseToDecrypt, HashMap<Integer, Character> decryptSchema) {
        StringBuilder result = new StringBuilder();
        try {
            if (phraseToDecrypt == null || phraseToDecrypt.trim().isEmpty()) {
                throw new IllegalArgumentException("текст не может быть полностью пустым");
            }

            String[] phraseItems = phraseToDecrypt.split("-");

            if (!phraseToDecrypt.matches("^[0-9\\-]+$") || phraseItems.length == 0) {
                throw new IllegalArgumentException("неверный формат шифрования текста");
            }

            for (String item : phraseItems) {
                Character currentItemValue = decryptSchema.get(Integer.parseInt(item));
                if (currentItemValue != null) {
                    result.append(currentItemValue);
                } else {
                    throw new IllegalArgumentException("текст не может содержать неподдерживаемые символы");
                }
            }

            return result.toString();
        } catch (IllegalArgumentException ex) {
            System.out.printf("\nОшибка: %s.", ex.getMessage());
            return "empty :(";
        }
    }
}
