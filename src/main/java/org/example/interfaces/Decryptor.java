package org.example.interfaces;

import java.util.HashMap;

public interface Decryptor {
    String decrypt(String itemToDecrypt, HashMap<Integer, Character> encryptSchema);
}
