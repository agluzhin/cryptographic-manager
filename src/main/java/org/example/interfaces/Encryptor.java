package org.example.interfaces;

import java.util.HashMap;

public interface Encryptor {
    String encrypt(String itemToEncrypt, HashMap<Character, Integer> encryptSchema);
}
